package cn.itcast.star.graph.core.service;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;
import cn.itcast.star.graph.core.pojo.UserResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface UserResultService extends IService<UserResult> {

    void insertUserResult(ComfyuiTask comfyuiTask, List<String> urls);
}
