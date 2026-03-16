package com.academic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.academic.entity.News;
import org.apache.ibatis.annotations.Mapper;

/**
 * 新闻Mapper接口
 *
 * @author Academic Team
 */
@Mapper
public interface NewsMapper extends BaseMapper<News> {
}
