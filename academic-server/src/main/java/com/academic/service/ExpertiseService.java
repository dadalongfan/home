package com.academic.service;

import com.academic.entity.Expertise;
import com.academic.mapper.ExpertiseMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 专业能力服务类
 */
@Service
public class ExpertiseService extends ServiceImpl<ExpertiseMapper, Expertise> {

    /**
     * 获取所有启用的专业能力（按排序顺序）
     */
    public List<Expertise> getActiveList() {
        return baseMapper.selectActiveList();
    }

    /**
     * 获取所有专业能力（后台管理用）
     */
    public List<Expertise> getAllList() {
        QueryWrapper<Expertise> wrapper = new QueryWrapper<>();
        wrapper.orderByAsc("sort_order", "id");
        return baseMapper.selectList(wrapper);
    }
}
