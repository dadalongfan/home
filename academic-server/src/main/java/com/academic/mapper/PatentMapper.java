package com.academic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.academic.entity.Patent;
import org.apache.ibatis.annotations.Mapper;

/**
 * 专利Mapper接口
 *
 * @author Academic Team
 */
@Mapper
public interface PatentMapper extends BaseMapper<Patent> {
}
