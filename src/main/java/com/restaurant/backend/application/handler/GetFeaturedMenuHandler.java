package com.restaurant.backend.application.handler;

// 引入工具包：包含系统调度(PipelinR)、数据库查询(MyBatis-Plus)、实体与常量、集合工具等
import an.awesome.pipelinr.Command;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.restaurant.backend.application.query.GetFeaturedMenuQuery;
import com.restaurant.backend.domain.entity.Dish;
import com.restaurant.backend.domain.constant.DishConstant;
import com.restaurant.backend.infrastructure.mapper.DishMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Component: 告诉 Spring Boot，把这个类当成系统里的“打工人”提前注册好，随叫随到。
 */
@Component
// 声明职责：本类专门负责接手处理【GetFeaturedMenuQuery】请求，并承诺最终交出【List<Dish>】结果。
public class GetFeaturedMenuHandler implements Command.Handler<GetFeaturedMenuQuery, List<Dish>> {

    /**
     * @Autowired: 自动接线。让 Spring 自动把操作数据库的 DishMapper 管道插到这里，免去手动创建。
     */
    @Autowired
    private DishMapper dishMapper;

    /**
     * handle: 核心工作区。请求一来，系统就会把任务丢进这个方法里执行。
     */
    @Override
    public List<Dish> handle(GetFeaturedMenuQuery query) {

        // ==========================================
        // 步骤 1：去数据库捞取基础数据
        // ==========================================

        // 1. 领一张具备防呆校验的“空白高级搜索表单”
        LambdaQueryWrapper<Dish> queryWrapper = new LambdaQueryWrapper<>();

        // 2. 填写表单：要求菜品的 Status（状态）必须等于（eq）AVAILABLE（已上架）
        queryWrapper.eq(Dish::getStatus, DishConstant.AVAILABLE);

        // 3. 将表单交给数据库管理员（dishMapper），查出所有符合条件的菜品，装进列表
        List<Dish> allAvailable = dishMapper.selectList(queryWrapper);

        // ==========================================
        // 步骤 2：在内存中利用纯 Lambda 优雅加工数据
        // ==========================================

        // 4. 彻底抛弃老式循环，将列表化作 Stream（流水线传送带）进行处理 [cite: 69]
        return allAvailable.stream()
                // 第一道关卡（过滤）：只保留价格小于 (< 0) 50 块钱的菜，贵的剔除
                .filter(dish -> dish.getPrice().compareTo(new BigDecimal("50.00")) < 0)
                // 第二道关卡（排序）：把剩下的菜，按价格从便宜到贵排好队
                .sorted((d1, d2) -> d1.getPrice().compareTo(d2.getPrice()))
                // 终点包装（收集）：把流水线上排好队的菜打包成全新的 List，直接返回交差
                .collect(Collectors.toList());
    }
}