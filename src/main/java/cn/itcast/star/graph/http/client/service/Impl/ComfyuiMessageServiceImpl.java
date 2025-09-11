package cn.itcast.star.graph.http.client.service.Impl;


import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;
import cn.itcast.star.graph.comfyui.client.pojo.MessageBase;
import cn.itcast.star.graph.core.job.RunTaskJob;
import cn.itcast.star.graph.core.service.RedisService;
import cn.itcast.star.graph.core.service.UserFundRecordService;
import cn.itcast.star.graph.http.client.service.ComfyuiMessageService;
import cn.itcast.star.graph.http.client.service.WsNoticeService;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.redisson.api.RSemaphore;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class ComfyuiMessageServiceImpl implements ComfyuiMessageService {

    @Autowired
    WsNoticeService wsNoticeService;
    @Autowired
    RedisService redisService;

    @Autowired
    RedissonClient redissonClient;

    @Autowired
    UserFundRecordService userFundRecordService;

    @Autowired
    StringRedisTemplate stringRedisTemplate;

    @Override
    public void handleMessage(MessageBase messageBase) {
        if ("progress".equals(messageBase.getType())){
            handleProgress(messageBase);
        }
        else if ("executed".equals(messageBase.getType())){
            handleExecuted(messageBase);
        }
        else if ("execution_err".equals(messageBase.getType())){
            handleErr(messageBase);
        }
        else if ("status".equals(messageBase.getType())){
            handleStatus(messageBase);
        }


    }

    private void handleStatus(MessageBase messageBase) {
        HashMap<String, Object> data = messageBase.getData();
        HashMap<String,Object> status = (HashMap<String, Object>) data.get("status");
        HashMap<String ,Object> exec_info = (HashMap<String, Object>) status.get("exec_info");
        Integer queue_remaining = (Integer) exec_info.get("queue_remaining");
        if (queue_remaining==0){
            RSemaphore semaphore = redissonClient.getSemaphore(RunTaskJob.TASK_RUN_SEMAPHORE);
            semaphore.release();
            System.out.println("当前可用的许可证数量："+semaphore.availablePermits());
        }


    }

    private void handleErr(MessageBase messageBase) {

        HashMap<String, Object> data = messageBase.getData();
        String promptId = (String) data.get("prompt_id"); // 任务ID
        wsNoticeService.sendError(promptId,data);
    }

    private void handleExecuted(MessageBase messageBase) {

        HashMap<String, Object> data = messageBase.getData();
        String prompt_id = (String) data.get("prompt_id");
        HashMap<String,Object> output = (HashMap<String, Object>) data.get("output");
        List<HashMap<String,Object>> images = (List<HashMap<String, Object>>) output.get("images");
        wsNoticeService.sendExecuted(prompt_id,images);
    }

    private void handleProgress(MessageBase messageBase) {
        HashMap<String, Object> data = messageBase.getData();
        String prompt_id = (String) data.get("prompt_id");
        wsNoticeService.sendProgress(prompt_id, data);

    }
}
