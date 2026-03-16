package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 研究方向实体类
 */
@Data
@TableName("research_directions")
public class ResearchDirection {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 研究方向名称
     */
    private String name;

    /**
     * 研究方向描述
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
