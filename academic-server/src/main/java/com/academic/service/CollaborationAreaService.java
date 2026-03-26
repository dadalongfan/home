package com.academic.service;

import com.academic.entity.CollaborationArea;
import com.academic.mapper.CollaborationAreaMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 合作领域服务类
 */
@Service
public class CollaborationAreaService extends ServiceImpl<CollaborationAreaMapper, CollaborationArea> {

    /**
     * 获取所有显示的合作领域（按排序顺序）
     */
    public List<CollaborationArea> getVisibleList() {
        return baseMapper.selectVisibleList();
    }

    /**
     * 获取所有合作领域（后台管理用）
     */
    public List<CollaborationArea> getAllList() {
        QueryWrapper<CollaborationArea> wrapper = new QueryWrapper<>();
        wrapper.orderByAsc("sort_order", "id");
        return baseMapper.selectList(wrapper);
    }
}
