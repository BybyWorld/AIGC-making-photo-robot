package cn.itcast.star.graph.core.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;


@Getter
@Setter
@TableName("sg_user_fund")
public class UserFund implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId
    Long id;

    @TableField(fill = FieldFill.INSERT)
    LocalDateTime createTime;

    Long score;

    @Version
    Long version;

    Long freezeScore;

    Long userId;
}
