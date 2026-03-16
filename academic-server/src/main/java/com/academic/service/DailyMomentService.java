package com.academic.service;

import com.academic.entity.DailyMoment;
import com.academic.mapper.DailyMomentMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 研途趣事服务层
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DailyMomentService {

    private final DailyMomentMapper momentMapper;

    /**
     * 获取所有趣事（前台用，只返回上架状态）
     */
    public List<DailyMoment> getAllMoments() {
        LambdaQueryWrapper<DailyMoment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DailyMoment::getStatus, 1);
        wrapper.orderByDesc(DailyMoment::getSortOrder)
               .orderByDesc(DailyMoment::getCreatedAt);
        return momentMapper.selectList(wrapper);
    }

    /**
     * 获取所有趣事（后台用）
     */
    public List<DailyMoment> getAllMomentsForAdmin() {
        LambdaQueryWrapper<DailyMoment> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(DailyMoment::getCreatedAt);
        return momentMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取趣事
     */
    public DailyMoment getMomentById(Integer id) {
        return momentMapper.selectById(id);
    }

    /**
     * 添加趣事
     */
    public boolean addMoment(DailyMoment moment) {
        return momentMapper.insert(moment) > 0;
    }

    /**
     * 更新趣事
     */
    public boolean updateMoment(DailyMoment moment) {
        return momentMapper.updateById(moment) > 0;
    }

    /**
     * 删除趣事
     */
    public boolean deleteMoment(Integer id) {
        return momentMapper.deleteById(id) > 0;
    }
}
