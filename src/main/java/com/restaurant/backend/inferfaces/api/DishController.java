package com.restaurant.backend.inferfaces.api;

import an.awesome.pipelinr.Pipeline;
import com.restaurant.backend.application.query.GetFeaturedMenuQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dishes")
public class DishController {

    @Autowired
    private Pipeline pipeline;

    @GetMapping("/featured")
    public Object getFeaturedMenu() {
        GetFeaturedMenuQuery query = new GetFeaturedMenuQuery();
        return pipeline.send(query);
    }
}
