package com.academic.mapper;

import com.academic.entity.AnnualEvent;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 年度大事件Mapper接口
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Mapper
public interface AnnualEventMapper extends BaseMapper<AnnualEvent> {
    // 继承 BaseMapper，自动获得CRUD方法
}
