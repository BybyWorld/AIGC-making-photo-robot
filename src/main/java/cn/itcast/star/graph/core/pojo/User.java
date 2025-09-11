package cn.itcast.star.graph.core.pojo;


import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.File;
import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Setter
@TableName("sg_user")
public class User implements Serializable {
    private static final long serialVersionUID = 1L;


    //用户表主键id，用雪花算法自动生成
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;


    //创建时间
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    //更新时间
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    //手机号码
    private String mobile;

    //登录密码
    private String password;

    //状态 0 正常 1 超时锁定  2 锁定  9 无效
    private Integer status;

    //姓名
    private String username;

    //邮箱
    private String email;

    //会员等级
    private Integer vipLevel;

    //逻辑删除
    private Integer deleted;

    //呢称
    private String nickname;

    //头像
    private String avatar;

    //性别
    private Integer gender;

}
