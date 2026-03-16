package com.academic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.academic.entity.Member;
import org.apache.ibatis.annotations.Mapper;

/**
 * 成员Mapper接口
 *
 * @author Academic Team
 */
@Mapper
public interface MemberMapper extends BaseMapper<Member> {
}
