package cn.itcast.star.graph.core.service.Impl;

import cn.itcast.star.graph.comfyui.client.pojo.ComfyuiModel;
import cn.itcast.star.graph.core.service.FreemarkerService;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Map;

@Service
public class FreemarkerServiceImpl implements FreemarkerService {

    @Autowired
    Configuration configuration;
    @Override
    public String renderText2Image(ComfyuiModel model) throws IOException, TemplateException {
        Template template = configuration.getTemplate("t2i.ft1h");
        StringWriter stringWriter = new StringWriter();
        template.process(Map.of("config",model),stringWriter);
        return stringWriter.toString();
    }
}
