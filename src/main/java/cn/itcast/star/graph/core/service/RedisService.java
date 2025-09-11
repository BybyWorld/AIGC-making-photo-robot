package cn.itcast.star.graph.core.service;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;

public interface RedisService {


    public ComfyuiTask addQueueTask(ComfyuiTask comfyuiTask);

//获取任务的方法
    public ComfyuiTask popQueueTask();

    void addStartTask(String promptId, ComfyuiTask task);

    ComfyuiTask getStartTask(String promptId);

    boolean hasQueueTask();
}
