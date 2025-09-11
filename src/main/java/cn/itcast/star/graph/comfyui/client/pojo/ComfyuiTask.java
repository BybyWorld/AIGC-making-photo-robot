package cn.itcast.star.graph.comfyui.client.pojo;

import lombok.Data;

import java.util.UUID;

@Data
public class ComfyuiTask {

    String id = UUID.randomUUID().toString();
    String wsClientId;
    ComfyuiRequestDto comfyuiRequestDto;
    String promptId;
    long index;
    long userId;
    int size;

    public ComfyuiTask(String wsClientId, ComfyuiRequestDto comfyuiRequestDto) {
        this.wsClientId = wsClientId;
        this.comfyuiRequestDto = comfyuiRequestDto;
    }
}
