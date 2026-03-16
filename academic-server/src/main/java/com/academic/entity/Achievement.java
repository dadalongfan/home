package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 阶段成就实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("achievements")
public class Achievement extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 成就ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 成就标题
     */
    private String title;

    /**
     * 成就描述
     */
    private String description;

    /**
     * 图标（emoji）
     */
    private String icon;

    /**
     * 标签（逗号分隔）
     */
    private String tags;

    /**
     * 排序顺序
     */
    private Integer sortOrder;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
