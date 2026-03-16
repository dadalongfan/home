package com.academic.service.impl;

import com.academic.entity.LeaderEducation;
import com.academic.mapper.LeaderEducationMapper;
import com.academic.service.LeaderEducationService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 负责人教育经历Service实现类
 *
 * @author Academic Team
 */
@Service
public class LeaderEducationServiceImpl extends ServiceImpl<LeaderEducationMapper, LeaderEducation> implements LeaderEducationService {

    @Override
    public List<LeaderEducation> getByLeaderId(Integer leaderId) {
        QueryWrapper<LeaderEducation> wrapper = new QueryWrapper<>();
        wrapper.eq("leader_id", leaderId)
                .orderByAsc("sort_order");
        return baseMapper.selectList(wrapper);
    }
}
