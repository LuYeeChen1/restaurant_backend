package com.restaurant.backend.infrastructure.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.restaurant.backend.domain.entity.Dish;
import org.apache.ibatis.annotations.Mapper;

@Mapper
// 只要继承 BaseMapper<Dish>，你就瞬间拥有了针对 Dish 表的几十种现成方法！
// 里面干干净净，没有任何容易写错的 SQL 字符串。
public interface DishMapper extends BaseMapper<Dish> {
}