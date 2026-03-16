package com.academic.mapper;

import com.academic.entity.Expertise;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 专业能力Mapper接口
 */
@Mapper
public interface ExpertiseMapper extends BaseMapper<Expertise> {

    /**
     * 查询所有启用的专业能力，按排序顺序排列
     */
    @Select("SELECT * FROM expertise WHERE status = 1 ORDER BY sort_order ASC, id ASC")
    List<Expertise> selectActiveList();
}
