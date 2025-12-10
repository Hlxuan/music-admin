package com.example.music_admin.service.impl;

import com.example.music_admin.entity.MusicRank;
import com.example.music_admin.mapper.MusicRankMapper;
import com.example.music_admin.service.IMusicRankService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 歌单评分 服务实现类
 * </p>
 *
 * @author Hlxuan.
 * @since 2025-12-10
 */
@Service
public class MusicRankServiceImpl extends ServiceImpl<MusicRankMapper, MusicRank> implements IMusicRankService {
    //获取mapper
    @Autowired
    MusicRankMapper rankMapper;

    @Override
    public int getScore(Integer songListId) {
        Integer score = rankMapper.getScore(songListId);
        //判断有没有该歌单的评分数据，没有则赋值为0，有则返回
        return score == null ? 0 : score;
    }
}
