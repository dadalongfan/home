package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 专业能力实体类
 */
@Data
@TableName("expertise")
public class Expertise {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 专业能力名称
     */
    private String name;

    /**
     * 专业能力描述
     */
    private String description;

    /**
     * 排序顺序（越小越靠前）
     */
    private Integer sortOrder;

    /**
     * 状态（0:隐藏 1:显示）
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
