package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 合作介绍实体类
 */
@Data
@TableName("partner_intro")
public class PartnerIntro {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 合作介绍内容
     */
    private String content;

    /**
     * 是否显示（0:隐藏 1:显示）
     */
    private Integer isVisible;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
