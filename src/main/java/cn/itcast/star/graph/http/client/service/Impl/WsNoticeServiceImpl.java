package cn.itcast.star.graph.http.client.service.Impl;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;
import cn.itcast.star.graph.core.service.RedisService;
import cn.itcast.star.graph.core.service.UserFundRecordService;
import cn.itcast.star.graph.core.service.UserResultService;
import cn.itcast.star.graph.http.client.service.WsNoticeService;
import com.alibaba.fastjson2.JSON;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
@Slf4j
public class WsNoticeServiceImpl implements WsNoticeService {

    @Autowired
    RedisService redisService;
    @Autowired
    SimpMessagingTemplate simpMessagingTemplate;

    @Autowired
    UserFundRecordService userFundRecordService;

    public final static String COMFYUI_QUEUE_TOPIC = "/topic/messages";


    @Autowired
    UserResultService userResultService;
    //发送给某用户
    @Override
    public void sendToUser(String wsClientId, String message) {
        simpMessagingTemplate.convertAndSendToUser(wsClientId, COMFYUI_QUEUE_TOPIC, message);

    }







    //发送给所有用户
    @Override
    public void sendToAll(String message) {
        simpMessagingTemplate.convertAndSend(COMFYUI_QUEUE_TOPIC, message);

    }

    @Override
    public void sendProgress(String prompt_id, HashMap<String, Object> data) {
        ComfyuiTask startTask = redisService.getStartTask(prompt_id);
        if (startTask!=null){
            data.put("type", "progress");
            sendToUser(startTask.getWsClientId(),JSON.toJSONString(data));
        }
    }

    @Override
    public void sendExecuted(String prompt_id, List<HashMap<String, Object>> images) {

        ComfyuiTask task = redisService.getStartTask(prompt_id);
        if (task!=null){
            List<String> urls = new ArrayList<>();
            for (HashMap image:images){
                urls.add(String.format("http://192.168.100.129:8188/view?filename=%s&type=%s&&subfolder=%s",image.get("filename"),image.get("type"),image.get("subfolder")));

            }
            HashMap<String, Object> temp = new HashMap<>();
            temp.put("type", "imageResult");
            temp.put("urls", urls);
            sendToUser(task.getWsClientId(), JSON.toJSONString(urls));
            userResultService.insertUserResult(task,urls);
            userFundRecordService.pointsDeduction(task.getUserId(), task.getSize());
        }


    }

    @Override
    public void sendError(String promptId, HashMap<String, Object> data) {
        ComfyuiTask task = redisService.getStartTask(promptId);
        if (task!=null){
            String wsClientId = task.getWsClientId();
            data.put("type", "exception_message");
            sendToUser(wsClientId,JSON.toJSONString(data));
            userFundRecordService.freezeReturn(task.getUserId(),task.getSize());
        }
    }

}
