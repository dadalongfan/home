package com.academic.service;

import com.academic.entity.ResearchDirection;
import com.academic.mapper.ResearchDirectionMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 研究方向服务类
 */
@Service
public class ResearchDirectionService extends ServiceImpl<ResearchDirectionMapper, ResearchDirection> {

    /**
     * 获取所有启用的研究方向（按排序顺序）
     */
    public List<ResearchDirection> getActiveList() {
        return baseMapper.selectActiveList();
    }

    /**
     * 获取所有研究方向（后台管理用）
     */
    public List<ResearchDirection> getAllList() {
        QueryWrapper<ResearchDirection> wrapper = new QueryWrapper<>();
        wrapper.orderByAsc("sort_order", "id");
        return baseMapper.selectList(wrapper);
    }
}
