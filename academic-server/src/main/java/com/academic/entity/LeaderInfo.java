package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 负责人信息实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("leader_info")
public class LeaderInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 负责人ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 负责人姓名
     */
    private String name;

    /**
     * 负责人职称
     */
    private String title;

    /**
     * 所属单位
     */
    private String institution;

    /**
     * 联系邮箱
     */
    private String email;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 个人简介（富文本）
     */
    private String introduction;

    /**
     * 团队简介（富文本）
     */
    private String teamIntroduction;

    /**
     * 头像URL
     */
    private String avatarUrl;

    /**
     * 地址
     */
    private String address;

    /**
     * 邮编
     */
    private String postcode;

}