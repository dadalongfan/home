package com.academic.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 研途趣事实体类
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("daily_moments")
public class DailyMoment extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 标题
     */
    private String title;

    /**
     * 图片URL
     */
    private String image;

    /**
     * 状态（0:下架 1:上架）
     */
    private Integer status;

    /**
     * 排序权重
     */
    private Integer sortOrder;
}
