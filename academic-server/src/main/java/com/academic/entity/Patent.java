package com.academic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 专利实体类
 *
 * @author Academic Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("patents")
public class Patent extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 专利ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 专利名称
     */
    private String title;

    /**
     * 专利号
     */
    private String patentNumber;

    /**
     * 发明人
     */
    private String inventors;

    /**
     * 专利类型
     */
    private String patentType;

    /**
     * 授权日期
     */
    private LocalDate authorizationDate;

    /**
     * 申请日期
     */
    private LocalDate applicationDate;

    /**
     * 状态（0:禁用 1:启用）
     */
    private Integer status;
}
