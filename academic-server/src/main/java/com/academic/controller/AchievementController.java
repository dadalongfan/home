package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.Achievement;
import com.academic.service.AchievementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 阶段成就控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/achievements")
public class AchievementController {

    @Autowired
    private AchievementService achievementService;

    /**
     * 获取所有阶段成就（仅启用的）
     *
     * @return 成就列表
     */
    @GetMapping("/list")
    public Result<List<Achievement>> getAllAchievements() {
        try {
            List<Achievement> achievements = achievementService.getAllAchievements();
            return Result.success(achievements);
        } catch (Exception e) {
            log.error("获取阶段成就列表失败: {}", e.getMessage());
            return Result.error("获取阶段成就列表失败");
        }
    }

    /**
     * 获取所有阶段成就（包括禁用的，后台用）
     *
     * @return 成就列表
     */
    @GetMapping("/list/all")
    public Result<List<Achievement>> getAllAchievementsWithDisabled() {
        try {
            List<Achievement> achievements = achievementService.getAllAchievementsWithDisabled();
            return Result.success(achievements);
        } catch (Exception e) {
            log.error("获取阶段成就列表失败: {}", e.getMessage());
            return Result.error("获取阶段成就列表失败");
        }
    }

    /**
     * 根据ID获取成就
     *
     * @param id 成就ID
     * @return 成就详情
     */
    @GetMapping("/{id}")
    public Result<Achievement> getAchievementById(@PathVariable Integer id) {
        try {
            Achievement achievement = achievementService.getAchievementById(id);
            if (achievement == null) {
                return Result.error("成就不存在");
            }
            return Result.success(achievement);
        } catch (Exception e) {
            log.error("获取成就详情失败: {}", e.getMessage());
            return Result.error("获取成就详情失败");
        }
    }

    /**
     * 添加成就
     *
     * @param achievement 成就对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addAchievement(@RequestBody Achievement achievement) {
        try {
            boolean success = achievementService.addAchievement(achievement);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加成就失败: {}", e.getMessage());
            return Result.error("添加成就失败");
        }
    }

    /**
     * 更新成就
     *
     * @param id           成就ID
     * @param achievement 成就对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateAchievement(@PathVariable Integer id, @RequestBody Achievement achievement) {
        try {
            achievement.setId(id);
            boolean success = achievementService.updateAchievement(achievement);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新成就失败: {}", e.getMessage());
            return Result.error("更新成就失败");
        }
    }

    /**
     * 删除成就
     *
     * @param id 成就ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteAchievement(@PathVariable Integer id) {
        try {
            boolean success = achievementService.deleteAchievement(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除成就失败: {}", e.getMessage());
            return Result.error("删除成就失败");
        }
    }
}
