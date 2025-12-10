package com.example.music_admin.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.music_admin.entity.SongList;
import com.example.music_admin.service.ISongListService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 歌单 前端控制器
 * </p>
 *
 * @author Hlxuan.
 * @since 2025-12-05
 */
@RestController
@RequestMapping("/songList")
public class SongListController {

    //业务层的对象
    @Autowired
    ISongListService songListService;

    //json的解析工具
    ObjectMapper jsonTool = new ObjectMapper();

    //查询歌单的请求    http://localhost:8085/music/songList/list
    @RequestMapping("/list")
    public String query() throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //查询所有
        List<SongList> list = songListService.list();
        // key - value
        result.put("list", list);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    //查询歌单的请求    http://localhost:8085/music/song-list/detail?songListId=${songListId}
    @RequestMapping("/detail")
    public String detail(Integer songListId) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //条件
        QueryWrapper<SongList> wrapper = new QueryWrapper<>();
        //根据歌单id查询
        wrapper.eq("id", songListId);
        //查询
        List<SongList> list = songListService.list(wrapper);
        // key - value
        result.put("list", list);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    //根据风格查询歌单的请求    http://localhost:8085/music/song-list/index_songList
    @RequestMapping("/style/detail")
    public String queryStyleDetail(String style) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //条件构造
        QueryWrapper<SongList> wrapper = new QueryWrapper<>();
        wrapper.like("style", style);
        //查询wrapper
        List<SongList> list = songListService.list(wrapper);
        // key - value
        result.put("list", list);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    //歌单根据title进行歌单模糊查询的请求处理方法-http
    @RequestMapping(value = "/likeTitle/detail", method = RequestMethod.GET)
    public String likeTitleDetail(String title) throws JsonProcessingException {
        //hashmap
        HashMap result = new HashMap();
        //
        QueryWrapper<SongList> wrapper = new QueryWrapper<>();
        wrapper.like("title", title);
        // 条件查询-title进行歌单模糊查询
        List<SongList> list = songListService.list(wrapper);
        //存放集合数据
        result.put("list", list);
        //返回json格式
        return jsonTool.writeValueAsString(result);
    }

}