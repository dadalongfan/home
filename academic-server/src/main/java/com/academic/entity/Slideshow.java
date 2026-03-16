package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 幻灯片实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("slideshow")
public class Slideshow extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 幻灯片ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 图片URL
     */
    private String imageUrl;

    /**
     * 标题
     */
    private String title;

    /**
     * 描述
     */
    private String description;

    /**
     * 排序顺序
     */
    private Integer sortOrder;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
