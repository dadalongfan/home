package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 项目实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("projects")
public class Project extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 项目ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 项目名称
     */
    private String name;

    /**
     * 项目类型（国家级/省部级/部委级/横向）
     */
    private String type;

    /**
     * 项目经费（万元）
     */
    private BigDecimal funding;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 承担角色（主持/参与）
     */
    private String role;

    /**
     * 项目编号
     */
    private String projectNumber;

    /**
     * 项目描述
     */
    private String description;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
