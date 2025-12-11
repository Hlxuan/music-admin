package com.example.music_admin.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.music_admin.entity.Singer;
import com.example.music_admin.entity.Song;
import com.example.music_admin.entity.SongList;
import com.example.music_admin.service.ISongListService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @RequestMapping("/list2")
    public String list(@RequestParam(required = false, defaultValue = "") String name,
                       @RequestParam(required = false, defaultValue = "1") Integer pageNum,
                       @RequestParam(required = false, defaultValue = "10") Integer size) throws JsonProcessingException {
        //定义一个map键值对的集合
        HashMap<String, Object> result = new HashMap();
        //构建条件构造器对象
        QueryWrapper<SongList> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(name != null && !name.equals(""), "name", name);
//       定义分页对象  页码、每页显示的记录数
        IPage<SongList> page = new Page<>(pageNum, size);
        //查询数据[注入条件进行查询]
        IPage<SongList> SongListIPage = songListService.page(page, queryWrapper);
        List<SongList> list = SongListIPage.getRecords();
        //将查询结果放入map集合中
        result.put("list", list);
        result.put("total", SongListIPage.getTotal());
        //返回json解析后的数据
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

    //定义一个修改歌单的请求方法   http://localhost:8085/music/songList/update  响应json格式的数据
    @RequestMapping("/update")
    public String update(@RequestBody SongList songList) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //调用了业务层的saveOrUpdate方法  判断是否有id【有id则是修改、没有则是新增】
        boolean update = songListService.saveOrUpdate(songList);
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
        boolean delete = songListService.removeById(id);
        // key - value
        result.put("success", delete);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

}