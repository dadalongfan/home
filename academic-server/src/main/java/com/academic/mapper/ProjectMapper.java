package com.academic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.academic.entity.Project;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目Mapper接口
 *
 * @author Academic Team
 */
@Mapper
public interface ProjectMapper extends BaseMapper<Project> {
}
