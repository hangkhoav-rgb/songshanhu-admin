package com.songshanhu.admin.quartz.util;

import java.util.Date;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.songshanhu.admin.common.constant.Constants;
import com.songshanhu.admin.common.constant.ScheduleConstants;
import com.songshanhu.admin.common.utils.ExceptionUtil;
import com.songshanhu.admin.common.utils.StringUtils;
import com.songshanhu.admin.common.utils.bean.BeanUtils;
import com.songshanhu.admin.common.utils.spring.SpringUtils;
import com.songshanhu.admin.quartz.domain.SysJob;
import com.songshanhu.admin.quartz.domain.SysJobLog;
import com.songshanhu.admin.quartz.service.ISysJobLogService;

/**
 * 鎶借薄quartz璋冪敤
 *
 * @author songshanhu
 */
public abstract class AbstractQuartzJob implements Job
{
    private static final Logger log = LoggerFactory.getLogger(AbstractQuartzJob.class);

    /**
     * 绾跨▼鏈湴鍙橀噺
     */
    private static ThreadLocal<Date> threadLocal = new ThreadLocal<>();

    @Override
    public void execute(JobExecutionContext context)
    {
        SysJob sysJob = new SysJob();
        BeanUtils.copyBeanProp(sysJob, context.getMergedJobDataMap().get(ScheduleConstants.TASK_PROPERTIES));
        try
        {
            before(context, sysJob);
            if (sysJob != null)
            {
                doExecute(context, sysJob);
            }
            after(context, sysJob, null);
        }
        catch (Exception e)
        {
            log.error("任务执行异常", e);
            after(context, sysJob, e);
        }
    }

    /**
     * 鎵ц鍓?
     *
     * @param context 宸ヤ綔鎵ц涓婁笅鏂囧璞?
     * @param sysJob 绯荤粺璁″垝浠诲姟
     */
    protected void before(JobExecutionContext context, SysJob sysJob)
    {
        threadLocal.set(new Date());
    }

    /**
     * 鎵ц鍚?
     *
     * @param context 宸ヤ綔鎵ц涓婁笅鏂囧璞?
     * @param sysJob 绯荤粺璁″垝浠诲姟
     */
    protected void after(JobExecutionContext context, SysJob sysJob, Exception e)
    {
        Date startTime = threadLocal.get();
        threadLocal.remove();

        final SysJobLog sysJobLog = new SysJobLog();
        sysJobLog.setJobName(sysJob.getJobName());
        sysJobLog.setJobGroup(sysJob.getJobGroup());
        sysJobLog.setInvokeTarget(sysJob.getInvokeTarget());
        sysJobLog.setStartTime(startTime);
        sysJobLog.setEndTime(new Date());
        long runMs = sysJobLog.getEndTime().getTime() - sysJobLog.getStartTime().getTime();
        sysJobLog.setJobMessage(sysJobLog.getJobName() + " 总共耗时：" + runMs + "毫秒");
        if (e != null)
        {
            sysJobLog.setStatus(Constants.FAIL);
            String errorMsg = StringUtils.substring(ExceptionUtil.getExceptionMessage(e), 0, 2000);
            sysJobLog.setExceptionInfo(errorMsg);
        }
        else
        {
            sysJobLog.setStatus(Constants.SUCCESS);
        }

        // 鍐欏叆鏁版嵁搴撳綋涓?
        SpringUtils.getBean(ISysJobLogService.class).addJobLog(sysJobLog);
    }

    /**
     * 鎵ц鏂规硶锛岀敱瀛愮被閲嶈浇
     *
     * @param context 宸ヤ綔鎵ц涓婁笅鏂囧璞?
     * @param sysJob 绯荤粺璁″垝浠诲姟
     * @throws Exception 鎵ц杩囩▼涓殑寮傚父
     */
    protected abstract void doExecute(JobExecutionContext context, SysJob sysJob) throws Exception;
}

