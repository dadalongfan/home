package com.academic.service;

import com.academic.entity.ResearchJourney;
import com.academic.mapper.ResearchJourneyMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 研究征途服务层
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ResearchJourneyService {

    private final ResearchJourneyMapper journeyMapper;

    /**
     * 分页查询征途（前台用，只返回上架状态）
     */
    public IPage<ResearchJourney> getJourneyPage(int page, int pageSize) {
        Page<ResearchJourney> pageParam = new Page<>(page, pageSize);
        LambdaQueryWrapper<ResearchJourney> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ResearchJourney::getStatus, 1);
        wrapper.orderByDesc(ResearchJourney::getSortOrder)
               .orderByDesc(ResearchJourney::getCreatedAt);
        return journeyMapper.selectPage(pageParam, wrapper);
    }

    /**
     * 获取所有征途（后台用）
     */
    public List<ResearchJourney> getAllJourneys() {
        LambdaQueryWrapper<ResearchJourney> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(ResearchJourney::getCreatedAt);
        return journeyMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取征途
     */
    public ResearchJourney getJourneyById(Integer id) {
        return journeyMapper.selectById(id);
    }

    /**
     * 添加征途
     */
    public boolean addJourney(ResearchJourney journey) {
        return journeyMapper.insert(journey) > 0;
    }

    /**
     * 更新征途
     */
    public boolean updateJourney(ResearchJourney journey) {
        return journeyMapper.updateById(journey) > 0;
    }

    /**
     * 删除征途
     */
    public boolean deleteJourney(Integer id) {
        return journeyMapper.deleteById(id) > 0;
    }
}
