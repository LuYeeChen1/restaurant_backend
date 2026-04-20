package com.restaurant.backend.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
// @TableName 明确指定这个实体类对应数据库中的 "dish" 表
@TableName("dish")
public class Dish {

    // @TableId 告诉框架这是主键，并且由数据库自动递增 (SERIAL)
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;
    private BigDecimal price;
    private String status;
}