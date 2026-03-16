package com.academic.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 研究征途实体类
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("research_journeys")
public class ResearchJourney extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 标题
     */
    private String title;

    /**
     * 封面图片URL
     */
    private String coverImage;

    /**
     * 摘要
     */
    private String summary;

    /**
     * 内容（富文本HTML）
     */
    private String content;

    /**
     * 状态（0:下架 1:上架）
     */
    private Integer status;

    /**
     * 排序权重
     */
    private Integer sortOrder;
}
