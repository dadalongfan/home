package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.DailyMoment;
import com.academic.service.DailyMomentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 研途趣事控制器
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Slf4j
@RestController
@RequestMapping("/daily-moments")
@RequiredArgsConstructor
public class DailyMomentController {

    private final DailyMomentService momentService;

    /**
     * 获取所有趣事（前台）
     */
    @GetMapping("/list")
    public Result<List<DailyMoment>> getAllMoments() {
        try {
            List<DailyMoment> result = momentService.getAllMoments();
            return Result.success(result);
        } catch (Exception e) {
            log.error("获取趣事列表失败: {}", e.getMessage());
            return Result.error("获取趣事列表失败");
        }
    }

    /**
     * 获取所有趣事（后台）
     */
    @GetMapping("/admin/list")
    public Result<List<DailyMoment>> getAllMomentsForAdmin() {
        try {
            List<DailyMoment> result = momentService.getAllMomentsForAdmin();
            return Result.success(result);
        } catch (Exception e) {
            log.error("获取趣事列表失败: {}", e.getMessage());
            return Result.error("获取趣事列表失败");
        }
    }

    /**
     * 获取趣事详情
     */
    @GetMapping("/{id}")
    public Result<DailyMoment> getMomentById(@PathVariable Integer id) {
        try {
            DailyMoment moment = momentService.getMomentById(id);
            if (moment == null) {
                return Result.error("趣事不存在");
            }
            return Result.success(moment);
        } catch (Exception e) {
            log.error("获取趣事详情失败: {}", e.getMessage());
            return Result.error("获取趣事详情失败");
        }
    }

    /**
     * 添加趣事（后台）
     */
    @PostMapping
    public Result<String> addMoment(@RequestBody DailyMoment moment) {
        try {
            boolean success = momentService.addMoment(moment);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加趣事失败: {}", e.getMessage());
            return Result.error("添加趣事失败");
        }
    }

    /**
     * 更新趣事（后台）
     */
    @PutMapping("/{id}")
    public Result<String> updateMoment(@PathVariable Integer id, @RequestBody DailyMoment moment) {
        try {
            moment.setId(id);
            boolean success = momentService.updateMoment(moment);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新趣事失败: {}", e.getMessage());
            return Result.error("更新趣事失败");
        }
    }

    /**
     * 删除趣事（后台）
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteMoment(@PathVariable Integer id) {
        try {
            boolean success = momentService.deleteMoment(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除趣事失败: {}", e.getMessage());
            return Result.error("删除趣事失败");
        }
    }
}
