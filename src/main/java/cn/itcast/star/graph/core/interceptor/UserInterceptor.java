package cn.itcast.star.graph.core.interceptor;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import cn.itcast.star.graph.core.dto.common.Result;
import cn.itcast.star.graph.core.dto.common.ResultCode;
import cn.itcast.star.graph.core.pojo.User;
import cn.itcast.star.graph.core.util.JWTUtils;
import cn.itcast.star.graph.core.util.UserUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class UserInterceptor implements HandlerInterceptor {
    //处理请求前的预处理
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
       //获取请求头的token
        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (StrUtil.isEmpty(header)){
            writeErrMsg(response);
            return false;
        }
        //校验token
        if (!JWTUtils.verify(header)){
            writeErrMsg(response);
            return false;
        }

        //获取用户信息,存入ThreadLocal中
        User user = JWTUtils.getUser(header);
        UserUtils.setUser(user);
        return true;

    }

    private void writeErrMsg(HttpServletResponse response) {

        //设置状态码和响应头
        response.setStatus(HttpStatus.UNAUTHORIZED.value());//401状态码
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);//指明响应体为JSON，响应头
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());//响应头,指明编码为utf8
        //设置响应体
        try(PrintWriter writer = response.getWriter()){
            Result<Object> result = Result.failed(ResultCode.ACCESS_UNAUTHORIZED);
            writer.print(result);
            writer.flush();
        }catch (Exception e){
            e.printStackTrace();
        }
    }


    //处理完请求之后的预处理
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
