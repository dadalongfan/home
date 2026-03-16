package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 招聘信息实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("recruitment")
public class Recruitment extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 招聘信息ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 信息类别
     */
    private String category;

    /**
     * 标题
     */
    private String title;

    /**
     * 内容（富文本）
     */
    private String content;

    /**
     * 排序顺序
     */
    private Integer sortOrder;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
