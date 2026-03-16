package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 奖励实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("honors")
public class Honor extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 奖励ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 奖励名称
     */
    private String title;

    /**
     * 奖励描述
     */
    private String description;

    /**
     * 获奖日期
     */
    private LocalDate awardDate;

    /**
     * 奖励级别
     */
    private String awardLevel;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
