package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合作伙伴实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("partners")
public class Partner extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 合作伙伴ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 合作单位名称
     */
    private String name;

    /**
     * Logo URL
     */
    private String logoUrl;

    /**
     * 合作描述
     */
    private String description;

    /**
     * 官网链接
     */
    private String website;

    /**
     * 合作类型
     */
    private String cooperationType;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
