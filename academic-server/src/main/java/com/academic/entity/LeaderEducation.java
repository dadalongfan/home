package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 负责人教育经历实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("leader_education")
public class LeaderEducation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 教育经历ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 负责人ID
     */
    private Integer leaderId;

    /**
     * 学位（学士、硕士、博士等）
     */
    private String degree;

    /**
     * 专业
     */
    private String major;

    /**
     * 学校/机构
     */
    private String institution;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 描述
     */
    private String description;

    /**
     * 排序顺序
     */
    private Integer sortOrder;
}