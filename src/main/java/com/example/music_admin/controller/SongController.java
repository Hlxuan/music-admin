package com.example.music_admin.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.music_admin.entity.Singer;
import com.example.music_admin.entity.Song;
import com.example.music_admin.entity.SongList;
import com.example.music_admin.service.ISongService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 歌曲 前端控制器
 * </p>
 *
 * @author Hlxuan.
 * @since 2025-10-17
 */
@RestController
@RequestMapping("/song")
public class SongController {

    @Autowired
    ISongService songService;

    //json的解析工具
    ObjectMapper jsonTool = new ObjectMapper();

    //1、根据歌手id查询歌曲  http://localhost:8085/music/song/singer/detail?singerId=2
    @RequestMapping("/singer/detail")
    public String singerDetail(Integer singerId) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //
        QueryWrapper<Song> wrapper = new QueryWrapper<>();
        wrapper.eq("singer_id", singerId);
        //调用了业务层的查询
        List<Song> list = songService.list(wrapper);
        // key - value
        result.put("list", list);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    //根据歌曲名查询歌曲的请求处理方法-http
    @RequestMapping(value = "/singerName/detail", method = RequestMethod.GET)
    public String singerNameDetail(String name) throws JsonProcessingException {
        //hashmap
        HashMap result = new HashMap();
        //查询条件like[模糊查询]
        QueryWrapper<Song> wrapper = new QueryWrapper<>();
        wrapper.like("name", name);
        //返回中间表的数据集合
        List<Song> list = songService.list(wrapper);
        //存放集合数据
        result.put("list", list);
        //返回json格式
        return jsonTool.writeValueAsString(result);
    }

    //查询歌曲的请求    http://localhost:8085/music/song-list/detail?id=${songId}
    @RequestMapping("/detail")
    public String detail(Integer id) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //条件
        QueryWrapper<Song> wrapper = new QueryWrapper<>();
        //根据歌单id查询
        wrapper.eq("id", id);
        //查询
        Song song = songService.getOne(wrapper);
        // key - value
        result.put("song", song);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    //定义一个修改歌曲的请求方法   http://localhost:8085/music/song/update  响应json格式的数据
    @RequestMapping("/update")
    public String update(@RequestBody Song song) throws JsonProcessingException {
        //map集合【键值对】
        HashMap result = new HashMap<>();
        //调用了业务层的saveOrUpdate方法  判断是否有id【有id则是修改、没有则是新增】
        boolean update = songService.saveOrUpdate(song);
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
        boolean delete = songService.removeById(id);
        // key - value
        result.put("success", delete);
        //返回json格式的数据【字符串】
        return jsonTool.writeValueAsString(result);
    }

    @RequestMapping("/list")
    public String list(@RequestParam(required = false, defaultValue = "") String name,
                       @RequestParam(required = false, defaultValue = "1") Integer pageNum,
                       @RequestParam(required = false, defaultValue = "10") Integer size) throws JsonProcessingException {
        //定义一个map键值对的集合
        HashMap<String, Object> result = new HashMap();
        //构建条件构造器对象
        QueryWrapper<Song> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(name != null && !name.equals(""), "name", name);
//       定义分页对象  页码、每页显示的记录数
        IPage<Song> page = new Page<>(pageNum, size);
        //查询数据[注入条件进行查询]
        IPage<Song> SingerIPage = songService.page(page, queryWrapper);
        List<Song> list = SingerIPage.getRecords();
        //将查询结果放入map集合中
        result.put("list", list);
        result.put("total", SingerIPage.getTotal());
        //返回json解析后的数据
        return jsonTool.writeValueAsString(result);
    }
}
