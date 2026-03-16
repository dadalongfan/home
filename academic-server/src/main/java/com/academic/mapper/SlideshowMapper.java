package com.academic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.academic.entity.Slideshow;
import org.apache.ibatis.annotations.Mapper;

/**
 * 幻灯片Mapper接口
 *
 * @author Academic Team
 */
@Mapper
public interface SlideshowMapper extends BaseMapper<Slideshow> {
}
