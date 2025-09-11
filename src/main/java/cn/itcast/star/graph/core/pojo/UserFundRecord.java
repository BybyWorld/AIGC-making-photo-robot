package cn.itcast.star.graph.core.pojo;


import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Setter
@TableName("sg_user_fund_record")
public class UserFundRecord implements Serializable {


    private static final long serialVersionUID = 1L;
    @TableId
    Long id;

    @TableField(fill = FieldFill.INSERT)
    LocalDateTime createTime;

    Integer fundType;

    Integer money;

    Long fundId;


}
