package com.example.music_admin.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.music_admin.entity.Song;
import com.example.music_admin.service.ISongService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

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
        ObjectMapper jsonTool = new ObjectMapper();
        return jsonTool.writeValueAsString(result);
    }
}
