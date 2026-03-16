package com.academic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.academic.entity.MemberRole;
import org.apache.ibatis.annotations.Mapper;

/**
 * 成员角色Mapper接口
 *
 * @author Academic Team
 */
@Mapper
public interface MemberRoleMapper extends BaseMapper<MemberRole> {
}
