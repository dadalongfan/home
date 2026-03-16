package com.academic.mapper;

import com.academic.entity.ResearchJourney;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 研究征途Mapper接口
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Mapper
public interface ResearchJourneyMapper extends BaseMapper<ResearchJourney> {
    // 继承 BaseMapper，自动获得CRUD方法
}
