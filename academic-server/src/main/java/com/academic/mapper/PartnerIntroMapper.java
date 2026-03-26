package com.academic.mapper;

import com.academic.entity.PartnerIntro;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 合作介绍Mapper接口
 */
@Mapper
public interface PartnerIntroMapper extends BaseMapper<PartnerIntro> {

    /**
     * 查询显示的合作介绍
     */
    @Select("SELECT * FROM partner_intro WHERE is_visible = 1 ORDER BY id DESC LIMIT 1")
    PartnerIntro selectVisibleOne();
}
