package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 成员实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("members")
public class Member extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 成员ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 角色ID，关联 member_roles 表
     */
    private Integer roleId;

    /**
     * 角色名称（非数据库字段，用于前端展示）
     */
    @TableField(exist = false)
    private String roleName;

    /**
     * 头像URL
     */
    private String avatarUrl;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 电话
     */
    private String phone;

    /**
     * 是否毕业
     */
    private Boolean isGraduated;

    /**
     * 荣誉标记
     */
    private String honors;

    /**
     * 个人简介
     */
    private String bio;

    /**
     * 研究方向
     */
    private String researchDirection;

    /**
     * 详细介绍（富文本）
     */
    private String detailContent;

    /**
     * 入学年份
     */
    private Integer enrollmentYear;

    /**
     * 专业
     */
    private String major;

    /**
     * 毕业去向
     */
    private String destination;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
