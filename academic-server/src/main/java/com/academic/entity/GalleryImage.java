package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 相册图片实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("gallery_images")
public class GalleryImage extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 图片ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 分类ID
     */
    private Integer categoryId;

    /**
     * 图片URL
     */
    private String imageUrl;

    /**
     * 图片描述
     */
    private String description;

    /**
     * 上传日期
     */
    private LocalDate uploadDate;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
