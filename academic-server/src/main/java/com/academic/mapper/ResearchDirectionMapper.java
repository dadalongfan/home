package com.academic.mapper;

import com.academic.entity.ResearchDirection;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 研究方向Mapper接口
 */
@Mapper
public interface ResearchDirectionMapper extends BaseMapper<ResearchDirection> {

    /**
     * 查询所有启用的研究方向，按排序顺序排列
     */
    @Select("SELECT * FROM research_directions WHERE status = 1 ORDER BY sort_order ASC, id ASC")
    List<ResearchDirection> selectActiveList();
}
