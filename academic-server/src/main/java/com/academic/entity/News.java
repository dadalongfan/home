package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 新闻实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("news")
public class News extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 新闻ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 新闻标题
     */
    private String title;

    /**
     * 新闻内容（富文本）
     */
    private String content;

    /**
     * 分类
     */
    private String category;

    /**
     * 是否重要新闻
     */
    private Boolean isImportant;

    /**
     * 发布日期
     */
    private LocalDate publishDate;

    /**
     * 状态（0:下架 1:上架）
     */
    private Integer status;
}
