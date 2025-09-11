package cn.itcast.star.graph.http.client.service;

import java.util.HashMap;
import java.util.List;

public interface WsNoticeService {

    void sendToUser(String wsClientId, String message);

    void sendToAll(String message);

    void sendProgress(String prompt_id, HashMap<String, Object> data);
//第一个是任务id,第二个是生图结果
    void sendExecuted(String prompt_id, List<HashMap<String, Object>> images);

    void sendError(String promptId, HashMap<String, Object> data);
}
