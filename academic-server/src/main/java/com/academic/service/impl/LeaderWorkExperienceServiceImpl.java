package com.academic.service.impl;

import com.academic.entity.LeaderWorkExperience;
import com.academic.mapper.LeaderWorkExperienceMapper;
import com.academic.service.LeaderWorkExperienceService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 负责人工作经历Service实现类
 *
 * @author Academic Team
 */
@Service
public class LeaderWorkExperienceServiceImpl extends ServiceImpl<LeaderWorkExperienceMapper, LeaderWorkExperience> implements LeaderWorkExperienceService {

    @Override
    public List<LeaderWorkExperience> getByLeaderId(Integer leaderId) {
        QueryWrapper<LeaderWorkExperience> wrapper = new QueryWrapper<>();
        wrapper.eq("leader_id", leaderId)
                .orderByAsc("sort_order");
        return baseMapper.selectList(wrapper);
    }
}
