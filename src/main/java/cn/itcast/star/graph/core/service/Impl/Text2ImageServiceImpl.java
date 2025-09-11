package cn.itcast.star.graph.core.service.Impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiModel;
import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiRequestDto;
import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiTask;


import cn.itcast.star.graph.core.dto.request.Text2ImageReqDto;
import cn.itcast.star.graph.core.dto.respone.Text2ImageResDto;
import cn.itcast.star.graph.core.service.*;
import cn.itcast.star.graph.core.util.UserUtils;
import freemarker.template.TemplateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;


@Service
public class Text2ImageServiceImpl implements Text2ImageService {


    @Autowired
    OllamaService ollamaService;

    @Autowired
    FreemarkerService freemarkerService;

    @Autowired
    RedisService redisService;

    @Autowired
    UserFundRecordService userFundRecordService;

    public static final String COMFYUI_CLIENT_ID = "star-graph";

    public ComfyuiTask getComfyuiTask(Text2ImageReqDto text2ImageReqDto) throws IOException, TemplateException {
        //封装ComfyuiModel
        ComfyuiModel comfyuiModel = BeanUtil.toBean(text2ImageReqDto, ComfyuiModel.class);
        comfyuiModel.setWidth(text2ImageReqDto.width());
        comfyuiModel.setHeight(text2ImageReqDto.height());
        comfyuiModel.setModelName(text2ImageReqDto.modelName());
        comfyuiModel.setSamplerName(text2ImageReqDto.samplerName());
        comfyuiModel.setScheduler(text2ImageReqDto.scheduler());
        //封装正向提示词和负向提示词
        comfyuiModel.setPropmt(String.format("(8k, best quality, masterpiece),(high detailed skin),%s",ollamaService.translate(comfyuiModel.getPropmt())));
        if (StrUtil.isNotEmpty(comfyuiModel.getReverse())){
            comfyuiModel.setReverse(ollamaService.translate(comfyuiModel.getReverse()));
        }
        comfyuiModel.setReverse(String.format("bad face,naked,bad finger,bad arm,bad leg,bad eye"));
        //渲染出请求comfyui所需的json
        String json = freemarkerService.renderText2Image(comfyuiModel);
        //构造出compyui生图所需的对象ComfyuiRequestDTO
        ComfyuiRequestDto comfyuiRequestDto = new ComfyuiRequestDto(COMFYUI_CLIENT_ID, JSONUtil.parseObj(json));
        return new ComfyuiTask(text2ImageReqDto.getClientId(), comfyuiRequestDto);


    }

    @Override
    public Text2ImageResDto propmt(Text2ImageReqDto text2ImageReqDto) {
        try{
            userFundRecordService.pointsFreeze(UserUtils.getUser().getId(),text2ImageReqDto.getSize());
            ComfyuiTask comfyuiTask = getComfyuiTask(text2ImageReqDto);
            comfyuiTask.setUserId(UserUtils.getUser().getId());
            comfyuiTask.setSize(text2ImageReqDto.getSize());
            comfyuiTask = redisService.addQueueTask(comfyuiTask);
            Text2ImageResDto text2ImageResDto = new Text2ImageResDto();
            text2ImageResDto.setPid(comfyuiTask.getId());
            text2ImageResDto.setQueueIndex(comfyuiTask.getIndex());
            return text2ImageResDto;


        }catch (Exception e){
            throw new RuntimeException(e);
        }

    }
}
