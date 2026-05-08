package com.songshanhu.admin.web.core.runner;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class DbBootstrapRunner implements CommandLineRunner
{
    private final DataSource dataSource;

    @Value("${db.bootstrap.enabled:false}")
    private boolean enabled;

    @Value("${db.bootstrap.scripts:}")
    private String scripts;

    public DbBootstrapRunner(DataSource dataSource)
    {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) throws Exception
    {
        if (!enabled)
        {
            return;
        }
        if (scripts == null || scripts.trim().isEmpty())
        {
            return;
        }

        try (Connection conn = dataSource.getConnection())
        {
            if (tableExists(conn, "sys_user"))
            {
                return;
            }
        }

        List<String> scriptPaths = new ArrayList<>();
        for (String p : scripts.split(","))
        {
            String v = p.trim();
            if (!v.isEmpty())
            {
                scriptPaths.add(v);
            }
        }
        if (scriptPaths.isEmpty())
        {
            return;
        }

        try (Connection conn = dataSource.getConnection())
        {
            conn.setAutoCommit(false);
            try (Statement stmt = conn.createStatement())
            {
                for (String scriptPath : scriptPaths)
                {
                    String sql = Files.readString(Path.of(scriptPath), StandardCharsets.UTF_8);
                    for (String statement : splitStatements(sql))
                    {
                        stmt.execute(statement);
                    }
                }
            }
            conn.commit();
        }
    }

    private boolean tableExists(Connection conn, String tableName) throws Exception
    {
        String sql = "select count(*) from information_schema.tables where table_schema = (select database()) and table_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setString(1, tableName);
            try (ResultSet rs = ps.executeQuery())
            {
                if (!rs.next())
                {
                    return false;
                }
                return rs.getLong(1) > 0;
            }
        }
    }

    private List<String> splitStatements(String sql)
    {
        String normalized = sql.replace("\uFEFF", "");
        List<String> result = new ArrayList<>();
        StringBuilder buf = new StringBuilder();
        boolean inSingleQuote = false;
        boolean inDoubleQuote = false;

        for (int i = 0; i < normalized.length(); i++)
        {
            char c = normalized.charAt(i);
            if (c == '\'' && !inDoubleQuote)
            {
                inSingleQuote = !inSingleQuote;
            }
            else if (c == '"' && !inSingleQuote)
            {
                inDoubleQuote = !inDoubleQuote;
            }

            if (c == ';' && !inSingleQuote && !inDoubleQuote)
            {
                String stmt = buf.toString().trim();
                buf.setLength(0);
                if (!stmt.isEmpty() && !stmt.startsWith("--") && !stmt.startsWith("#"))
                {
                    result.add(stmt);
                }
                continue;
            }
            buf.append(c);
        }

        String tail = buf.toString().trim();
        if (!tail.isEmpty() && !tail.startsWith("--") && !tail.startsWith("#"))
        {
            result.add(tail);
        }
        return result;
    }
}

