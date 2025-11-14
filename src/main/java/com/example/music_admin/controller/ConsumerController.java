package com.example.music_admin.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.music_admin.entity.Consumer;
import com.example.music_admin.service.IConsumerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 用户 前端控制器
 * </p>
 *
 * @author Hlxuan.
 * @since 2025-10-17
 */
@RestController
@RequestMapping("/consumer")
public class ConsumerController {

    //获取业务层对象
    @Autowired
    IConsumerService consumerService;

    //json的解析工具
    ObjectMapper jsonTool = new ObjectMapper();

    //查询user的请求    http://localhost:8085/music/consumer/list?pageNum=2&size=4
    @RequestMapping("/list")
    public String query(
            @RequestParam(required = false, defaultValue = "") String name,
            @RequestParam(required = false, defaultValue = "1") Integer pageNum,
            @RequestParam(required = false, defaultValue = "4") Integer size
    ) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //构建查询条件
        QueryWrapper<Consumer> wrapper = new QueryWrapper<>();
        //条件：username的like模糊查询
        wrapper.like(name != null && !name.equals(""), "username", name);

        //提供分页对象  页码、每页查询条数
        Page page = new Page<>(pageNum,size);
        //调用了业务层的page方法分页查询
        Page<Consumer> pageResult = consumerService.page(page, wrapper);
        //从分页的结果对象中获取集合list
        List<Consumer> list = pageResult.getRecords();

        // key - value
        result.put("list", list);
        result.put("total", pageResult.getTotal());
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    //定义一个修改用户的请求方法   http://localhost:8085/music/consumer/update  响应json格式的数据
    @RequestMapping("/update")
    public String update(@RequestBody Consumer consumer) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //调用了业务层的saveOrUpdate方法  判断是否有id【有id则是修改、没有则是新增】
        boolean update = consumerService.saveOrUpdate(consumer);
        // key - value
        result.put("success", update);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    @RequestMapping("/delete")
    public String delete(Integer id) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //调用了业务层的removeById方法
        boolean delete = consumerService.removeById(id);
        // key - value
        result.put("success", delete);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

}