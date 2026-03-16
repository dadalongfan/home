package com.academic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.academic.entity.Recruitment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 招聘信息Mapper接口
 *
 * @author Academic Team
 */
@Mapper
public interface RecruitmentMapper extends BaseMapper<Recruitment> {
}
