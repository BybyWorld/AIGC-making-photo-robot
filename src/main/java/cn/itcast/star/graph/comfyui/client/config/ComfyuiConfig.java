package cn.itcast.star.graph.comfyui.client.config;

import cn.hutool.http.HttpInterceptor;
import cn.itcast.star.graph.comfyui.client.api.ComfyuiApi;
import cn.itcast.star.graph.comfyui.client.handler.ComfyuiMessageHandler;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.client.WebSocketClient;
import org.springframework.web.socket.client.WebSocketConnectionManager;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.util.concurrent.TimeUnit;

@Configuration
public class ComfyuiConfig {

    @Bean
    public ComfyuiApi comfyuiApi(){

        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .addInterceptor(httpLoggingInterceptor)
                .retryOnConnectionFailure(true)
                .connectTimeout(30, TimeUnit.SECONDS)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://")
                .client(okHttpClient)
                .addConverterFactory(JacksonConverterFactory.create())
                .build();
        ComfyuiApi api = retrofit.create(ComfyuiApi.class);
        return api;
    }


    @Bean
    public ComfyuiMessageHandler comfyuiMessageHandler(){
        return new ComfyuiMessageHandler();
    }

    @Bean
    public WebSocketConnectionManager webSocketConnectionManager(ComfyuiMessageHandler comfyuiMessageHandler){
        WebSocketClient webSocketClient = new StandardWebSocketClient();
        String url = "";
        WebSocketConnectionManager webSocketConnectionManager = new WebSocketConnectionManager(webSocketClient, comfyuiMessageHandler, url);
        webSocketConnectionManager.start();
        return webSocketConnectionManager;

    }

}
