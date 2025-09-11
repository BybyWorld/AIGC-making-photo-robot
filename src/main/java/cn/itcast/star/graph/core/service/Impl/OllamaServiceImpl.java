package cn.itcast.star.graph.core.service.Impl;

import cn.itcast.star.graph.core.service.OllamaService;
import cn.itcast.star.graph.ollama.client.api.OllamaApi;
import cn.itcast.star.graph.ollama.client.pojo.OllamaChatRequest;
import cn.itcast.star.graph.ollama.client.pojo.OllamaChatRespone;
import cn.itcast.star.graph.ollama.client.pojo.OllamaMessage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;


@Service
public class OllamaServiceImpl implements OllamaService {

    @Autowired
    OllamaApi ollamaApi;
    @Override
    public String translate(String propmt) throws IOException {

        OllamaMessage ollamaMessage = new OllamaMessage();
        ollamaMessage.setContent(String.format("请把下面文本翻译成英文：\n%s",propmt));
        ollamaMessage.setRole("user");
        OllamaChatRequest ollamaChatRequest = new OllamaChatRequest();
        ollamaChatRequest.setModel("qwen2:0.5b");
        ollamaChatRequest.setMessages(List.of(ollamaMessage));
        Call<OllamaChatRespone> chat = ollamaApi.chat(ollamaChatRequest);
        Response<OllamaChatRespone> execute=null;
        execute = chat.execute();
        if (execute.isSuccessful()){
            OllamaChatRespone body = execute.body();
            System.out.println(body);
            return execute.body().getMessage().getContent();
        }
        return propmt;


    }
}
