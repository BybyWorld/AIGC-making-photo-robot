package cn.itcast.star.graph.core.service;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiModel;
import freemarker.template.TemplateException;

import java.io.IOException;

public interface FreemarkerService {
    public String renderText2Image(ComfyuiModel model) throws IOException, TemplateException;
}
