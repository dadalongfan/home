package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 论文实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("papers")
public class Paper extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 论文ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 论文标题
     */
    private String title;

    /**
     * 作者列表
     */
    private String authors;

    /**
     * 期刊名称
     */
    private String journal;

    /**
     * 发表年份
     */
    private Integer year;

    /**
     * 卷号
     */
    private String volume;

    /**
     * 期号
     */
    private String issue;

    /**
     * 页码
     */
    private String pages;

    /**
     * DOI
     */
    private String doi;

    /**
     * PDF文件URL
     */
    private String pdfUrl;

    /**
     * 类型（journal:期刊论文 conference:会议论文）
     */
    private String type;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
