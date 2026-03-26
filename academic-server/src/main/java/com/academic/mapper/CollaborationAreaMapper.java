package com.academic.mapper;

import com.academic.entity.CollaborationArea;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 合作领域Mapper接口
 */
@Mapper
public interface CollaborationAreaMapper extends BaseMapper<CollaborationArea> {

    /**
     * 查询所有显示的合作领域，按排序顺序排列
     */
    @Select("SELECT * FROM collaboration_areas WHERE is_visible = 1 ORDER BY sort_order ASC, id ASC")
    List<CollaborationArea> selectVisibleList();
}
