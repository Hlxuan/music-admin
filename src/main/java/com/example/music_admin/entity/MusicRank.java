package com.example.music_admin.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 歌单评分
 * </p>
 *
 * @author Hlxuan.
 * @since 2025-12-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("music_rank")
public class MusicRank implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 歌单编号
     */
    @TableField("songListId")
    private Long songListId;

    /**
     * 用户
     */
    @TableField("consumerId")
    private Long consumerId;

    /**
     * 评分
     */
    private Integer score;


}
