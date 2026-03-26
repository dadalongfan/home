package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 成员角色实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("member_roles")
public class MemberRole extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 角色ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 角色名称
     */
    private String name;

    /**
     * 排序顺序（越小越靠前）
     */
    private Integer sortOrder;

    /**
     * 是否显示
     */
    private Boolean isVisible;

    /**
     * 是否可点击进入详情页
     */
    private Boolean isClickable;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
