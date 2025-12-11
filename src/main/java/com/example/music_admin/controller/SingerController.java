package com.example.music_admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.music_admin.entity.Consumer;
import com.example.music_admin.entity.Singer;
import com.example.music_admin.entity.Singer;
import com.example.music_admin.service.ISingerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 歌手 前端控制器
 * </p>
 *
 * @author Hlxuan.
 * @since 2025-10-17
 */
@RestController
@RequestMapping("/singer")
public class SingerController {

    //获取业务层的对象
    @Autowired
    ISingerService singerService;

    //json的解析工具
    ObjectMapper jsonTool = new ObjectMapper();

    //根据name进行模糊查询操作
    // http://localhost:8085/music/singer/list?pageNum=2&size=4
    @RequestMapping("/list")
    public String list(@RequestParam(required = false, defaultValue = "") String name,
                       @RequestParam(required = false, defaultValue = "1") Integer pageNum,
                       @RequestParam(required = false, defaultValue = "10") Integer size) throws JsonProcessingException {
        //定义一个map键值对的集合
        HashMap<String, Object> result = new HashMap();
        //构建条件构造器对象
        QueryWrapper<Singer> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(name != null && !name.equals(""), "name", name);
//       定义分页对象  页码、每页显示的记录数
        IPage<Singer> page = new Page<>(pageNum, size);
        //查询数据[注入条件进行查询]
        IPage<Singer> SingerIPage = singerService.page(page, queryWrapper);
        List<Singer> list = SingerIPage.getRecords();
        //将查询结果放入map集合中
        result.put("list", list);
        result.put("total", SingerIPage.getTotal());
        //返回json解析后的数据
        return jsonTool.writeValueAsString(result);
    }

    //1、根据性别分类查询歌手列表  http://localhost:8085/music/song/singer/sex?sex=2
    @RequestMapping("/sex/detail")
    public String detail(Integer sex) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //查询条件 sex
        QueryWrapper<Singer> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("sex", sex);
        //调用了业务层的查询
        List<Singer> listSongs = singerService.list(queryWrapper);
        // key - value
        result.put("list", listSongs);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    //定义一个修改歌手的请求方法   http://localhost:8085/music/singer/update  响应json格式的数据
    @RequestMapping("/update")
    public String update(@RequestBody Singer singer) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //调用了业务层的saveOrUpdate方法  判断是否有id【有id则是修改、没有则是新增】
        boolean update = singerService.saveOrUpdate(singer);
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
        boolean delete = singerService.removeById(id);
        // key - value
        result.put("success", delete);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

}