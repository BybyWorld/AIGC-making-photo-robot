package cn.itcast.star.graph.core.service.Impl;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;
import cn.itcast.star.graph.core.mapper.UserResultMapper;
import cn.itcast.star.graph.core.pojo.UserResult;
import cn.itcast.star.graph.core.service.UserResultService;
import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
@Transactional
@Slf4j
public class UserResultServiceImpl extends ServiceImpl<UserResultMapper,UserResult> implements UserResultService {


    @Override
    public void insertUserResult(ComfyuiTask comfyuiTask, List<String> urls) {
        //记录生成结果
        List<UserResult> list = new ArrayList<>();
        long userId = comfyuiTask.getUserId();
        for (String url:urls){
            UserResult userResult = new UserResult();
            userResult.setUrl(url);
            userResult.setCreatedTime(LocalDateTime.now());
            userResult.setCollect(0);
            userResult.setUserId(userId);
            list.add(userResult);
        }

        this.saveBatch(list);
    }
}
