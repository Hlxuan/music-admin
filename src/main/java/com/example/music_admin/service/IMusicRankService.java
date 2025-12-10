package com.example.music_admin.service;

import com.example.music_admin.entity.MusicRank;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 歌单评分 服务类
 * </p>
 *
 * @author Hlxuan.
 * @since 2025-12-10
 */
public interface IMusicRankService extends IService<MusicRank> {
        public int getScore(Integer songListId);
}
