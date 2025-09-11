package cn.itcast.star.graph;


import cn.itcast.star.graph.comfyui.client.api.ComfyuiApi;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

@SpringBootTest
public class ComfyuiApiTest {

    @Autowired
    public ComfyuiApi comfyuiApi;

    @Test
    public void test() throws IOException {

        System.out.println(comfyuiApi.getSystemStats().execute().body());

    }
}
