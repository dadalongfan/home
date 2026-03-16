package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.academic.entity.Achievement;
import com.academic.mapper.AchievementMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 阶段成就服务层
 *
 * @author Academic Team
 */
@Service
public class AchievementService {

    @Autowired
    private AchievementMapper achievementMapper;

    /**
     * 获取所有阶段成就
     *
     * @return 成就列表
     */
    public List<Achievement> getAllAchievements() {
        LambdaQueryWrapper<Achievement> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Achievement::getStatus, 1);
        wrapper.orderByAsc(Achievement::getSortOrder);
        return achievementMapper.selectList(wrapper);
    }

    /**
     * 获取所有阶段成就（包括禁用的）
     *
     * @return 成就列表
     */
    public List<Achievement> getAllAchievementsWithDisabled() {
        LambdaQueryWrapper<Achievement> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Achievement::getSortOrder);
        return achievementMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取成就
     *
     * @param id 成就ID
     * @return 成就对象
     */
    public Achievement getAchievementById(Integer id) {
        return achievementMapper.selectById(id);
    }

    /**
     * 添加成就
     *
     * @param achievement 成就对象
     * @return 是否成功
     */
    public boolean addAchievement(Achievement achievement) {
        return achievementMapper.insert(achievement) > 0;
    }

    /**
     * 更新成就
     *
     * @param achievement 成就对象
     * @return 是否成功
     */
    public boolean updateAchievement(Achievement achievement) {
        return achievementMapper.updateById(achievement) > 0;
    }

    /**
     * 删除成就
     *
     * @param id 成就ID
     * @return 是否成功
     */
    public boolean deleteAchievement(Integer id) {
        return achievementMapper.deleteById(id) > 0;
    }

    /**
     * 更新排序
     *
     * @param id        成就ID
     * @param sortOrder 新的排序值
     * @return 是否成功
     */
    public boolean updateSortOrder(Integer id, Integer sortOrder) {
        LambdaUpdateWrapper<Achievement> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Achievement::getId, id);
        wrapper.set(Achievement::getSortOrder, sortOrder);
        return achievementMapper.update(null, wrapper) > 0;
    }
}
