package com.academic.service;

import com.academic.entity.AnnualEvent;
import com.academic.mapper.AnnualEventMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 年度大事件服务层
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AnnualEventService {

    private final AnnualEventMapper eventMapper;

    /**
     * 获取最新一年的事件（前台用）
     */
    public AnnualEvent getLatestEvent() {
        LambdaQueryWrapper<AnnualEvent> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AnnualEvent::getStatus, 1);
        wrapper.orderByDesc(AnnualEvent::getYear);
        wrapper.last("LIMIT 1");
        return eventMapper.selectOne(wrapper);
    }

    /**
     * 根据年份获取事件
     */
    public AnnualEvent getEventByYear(Integer year) {
        LambdaQueryWrapper<AnnualEvent> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AnnualEvent::getStatus, 1);
        wrapper.eq(AnnualEvent::getYear, year);
        return eventMapper.selectOne(wrapper);
    }

    /**
     * 获取所有事件（后台用）
     */
    public List<AnnualEvent> getAllEvents() {
        LambdaQueryWrapper<AnnualEvent> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(AnnualEvent::getYear);
        return eventMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取事件
     */
    public AnnualEvent getEventById(Integer id) {
        return eventMapper.selectById(id);
    }

    /**
     * 添加事件
     */
    public boolean addEvent(AnnualEvent event) {
        return eventMapper.insert(event) > 0;
    }

    /**
     * 更新事件
     */
    public boolean updateEvent(AnnualEvent event) {
        return eventMapper.updateById(event) > 0;
    }

    /**
     * 删除事件
     */
    public boolean deleteEvent(Integer id) {
        return eventMapper.deleteById(id) > 0;
    }

    /**
     * 获取所有年份列表（前台用）
     */
    public List<Integer> getYears() {
        LambdaQueryWrapper<AnnualEvent> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AnnualEvent::getStatus, 1);
        wrapper.orderByDesc(AnnualEvent::getYear);
        wrapper.select(AnnualEvent::getYear);
        return eventMapper.selectObjs(wrapper);
    }
}
