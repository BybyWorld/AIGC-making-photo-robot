package cn.itcast.star.graph.core.util;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.jwt.JWT;
import cn.itcast.star.graph.core.pojo.User;

public class JWTUtils {
    static String key = "itheima.com";
    public static String createJWT(long id,String name){
        String token = JWT.create().setPayload("uid", id)
                .setPayload("uname", name)
                .setExpiresAt(DateTime.now().offsetNew(DateField.DAY_OF_YEAR, 1))
                .setKey(key.getBytes())
                .sign();
        return token;

    }

    public static boolean verify(String token){
        try {
            return JWT.of(token).setKey(key.getBytes()).verify();
        } catch (Exception e) {
            return false;
        }
    }

    public static User getUser(String token){
        try {
            JWT jwt = JWT.of(token).setKey(key.getBytes());
            User user = new User();
            user.setId(jwt.getPayload("uid")==null?null: NumberUtil.parseLong(jwt.getPayload("uid").toString()));
            user.setUsername(jwt.getPayload("uname").toString());
            return user;
        } catch (Exception e) {
            return null;

        }
    }

}
