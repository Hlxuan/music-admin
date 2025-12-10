package com.example.music_admin.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.music_admin.entity.Collect;
import com.example.music_admin.service.ICollectService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 收藏信息 前端控制器
 * </p>
 *
 * @author Hlxuan.
 * @since 2025-12-10
 */
@RestController
@RequestMapping("/collection")
public class CollectController {
    //业务层的对象
    @Autowired
    ICollectService collectService;

    //json的解析工具
    ObjectMapper jsonTool = new ObjectMapper();

    //1、根据用户id查询歌曲id数组  http://localhost:8085/music/collection/detail?userId=2
    @RequestMapping("/detail")
    public String singerDetail(Integer userId) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //
        QueryWrapper<Collect> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        //调用了业务层的查询
        List<Collect> list = collectService.list(wrapper);
        // key - value
        result.put("list", list);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }
}
