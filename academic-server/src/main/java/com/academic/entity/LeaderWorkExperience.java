package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 负责人工作经历实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("leader_work_experience")
public class LeaderWorkExperience extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 工作经历ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 负责人ID
     */
    private Integer leaderId;

    /**
     * 职位
     */
    private String position;

    /**
     * 公司/机构
     */
    private String company;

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