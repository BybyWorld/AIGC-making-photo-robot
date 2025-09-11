package cn.itcast.star.graph.http.client.service;

import cn.itcast.star.graph.comfyui.client.pojo.MessageBase;
import com.mysql.cj.protocol.Message;

public interface ComfyuiMessageService {

    void handleMessage(MessageBase messageBase);




}
