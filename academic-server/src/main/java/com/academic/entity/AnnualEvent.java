package com.academic.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 年度大事件实体类
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("annual_events")
public class AnnualEvent extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 事件内容（富文本）
     */
    private String content;

    /**
     * 所属年份
     */
    private Integer year;

    /**
     * 状态（0:下架 1:上架）
     */
    private Integer status;
}
