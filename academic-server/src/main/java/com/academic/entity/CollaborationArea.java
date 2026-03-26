package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 合作领域实体类
 */
@Data
@TableName("collaboration_areas")
public class CollaborationArea {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 领域标题
     */
    private String title;

    /**
     * 领域描述
     */
    private String description;

    /**
     * 图标（emoji或图标类名）
     */
    private String icon;

    /**
     * 排序顺序（越小越靠前）
     */
    private Integer sortOrder;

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
