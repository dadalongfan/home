package com.academic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.academic.entity.Paper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 论文Mapper接口
 *
 * @author Academic Team
 */
@Mapper
public interface PaperMapper extends BaseMapper<Paper> {
}
