package com.songshanhu.admin.web.controller.tool;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.songshanhu.admin.common.core.controller.BaseController;
import com.songshanhu.admin.common.core.domain.R;
import com.songshanhu.admin.common.utils.StringUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * swagger 鐢ㄦ埛娴嬭瘯鏂规硶
 *
 * @author songshanhu
 */
@Tag(name = "鐢ㄦ埛淇℃伅绠＄悊")
@RestController
@RequestMapping("/test/user")
public class TestController extends BaseController
{
    private final static Map<Integer, UserEntity> users = new LinkedHashMap<Integer, UserEntity>();
    {
        users.put(1, new UserEntity(1, "admin", "admin123", "15888888888"));
        users.put(2, new UserEntity(2, "ry", "admin123", "15666666666"));
    }
    
    @Operation(summary = "鑾峰彇鐢ㄦ埛鍒楄〃")
    @GetMapping("/list")
    public R<List<UserEntity>> userList()
    {
        List<UserEntity> userList = new ArrayList<UserEntity>(users.values());
        return R.ok(userList);
    }
    
    @Operation(summary = "鑾峰彇鐢ㄦ埛璇︾粏")
    @GetMapping("/{userId}")
    public R<UserEntity> getUser(@PathVariable(name = "userId")
    Integer userId)
    {
        if (!users.isEmpty() && users.containsKey(userId))
        {
            return R.ok(users.get(userId));
        }
        else
        {
            return R.fail("用户不存在");
        }
    }
    
    @Operation(summary = "鏂板鐢ㄦ埛")
    @PostMapping("/save")
    public R<String> save(UserEntity user)
    {
        if (StringUtils.isNull(user) || StringUtils.isNull(user.getUserId()))
        {
            return R.fail("鐢ㄦ埛ID涓嶈兘涓虹┖");
        }
        users.put(user.getUserId(), user);
        return R.ok();
    }
    
    @Operation(summary = "鏇存柊鐢ㄦ埛")
    @PutMapping("/update")
    public R<String> update(@RequestBody
    UserEntity user)
    {
        if (StringUtils.isNull(user) || StringUtils.isNull(user.getUserId()))
        {
            return R.fail("鐢ㄦ埛ID涓嶈兘涓虹┖");
        }
        if (users.isEmpty() || !users.containsKey(user.getUserId()))
        {
            return R.fail("用户不存在");
        }
        users.remove(user.getUserId());
        users.put(user.getUserId(), user);
        return R.ok();
    }
    
    @Operation(summary = "鍒犻櫎鐢ㄦ埛淇℃伅")
    @DeleteMapping("/{userId}")
    public R<String> delete(@PathVariable(name = "userId")
    Integer userId)
    {
        if (!users.isEmpty() && users.containsKey(userId))
        {
            users.remove(userId);
            return R.ok();
        }
        else
        {
            return R.fail("用户不存在");
        }
    }
}

@Schema(description = "鐢ㄦ埛瀹炰綋")
class UserEntity
{
    @Schema(title = "鐢ㄦ埛ID")
    private Integer userId;
    
    @Schema(title = "鐢ㄦ埛鍚嶇О")
    private String username;
    
    @Schema(title = "鐢ㄦ埛瀵嗙爜")
    private String password;
    
    @Schema(title = "鐢ㄦ埛鎵嬫満")
    private String mobile;
    
    public UserEntity()
    {
        
    }
    
    public UserEntity(Integer userId, String username, String password, String mobile)
    {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.mobile = mobile;
    }
    
    public Integer getUserId()
    {
        return userId;
    }
    
    public void setUserId(Integer userId)
    {
        this.userId = userId;
    }
    
    public String getUsername()
    {
        return username;
    }
    
    public void setUsername(String username)
    {
        this.username = username;
    }
    
    public String getPassword()
    {
        return password;
    }
    
    public void setPassword(String password)
    {
        this.password = password;
    }
    
    public String getMobile()
    {
        return mobile;
    }
    
    public void setMobile(String mobile)
    {
        this.mobile = mobile;
    }
}

