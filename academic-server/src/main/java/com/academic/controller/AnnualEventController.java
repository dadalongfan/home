package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.AnnualEvent;
import com.academic.service.AnnualEventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 年度大事件控制器
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Slf4j
@RestController
@RequestMapping("/annual-events")
@RequiredArgsConstructor
public class AnnualEventController {

    private final AnnualEventService eventService;

    /**
     * 获取最新一年的事件（前台）
     */
    @GetMapping("/latest")
    public Result<AnnualEvent> getLatestEvent() {
        try {
            AnnualEvent event = eventService.getLatestEvent();
            if (event == null) {
                return Result.error("暂无年度大事件");
            }
            return Result.success(event);
        } catch (Exception e) {
            log.error("获取年度大事件失败: {}", e.getMessage());
            return Result.error("获取年度大事件失败");
        }
    }

    /**
     * 根据年份获取事件
     */
    @GetMapping("/year/{year}")
    public Result<AnnualEvent> getEventByYear(@PathVariable Integer year) {
        try {
            AnnualEvent event = eventService.getEventByYear(year);
            if (event == null) {
                return Result.error("该年份暂无数据");
            }
            return Result.success(event);
        } catch (Exception e) {
            log.error("获取事件失败: {}", e.getMessage());
            return Result.error("获取事件失败");
        }
    }

    /**
     * 获取所有事件（后台）
     */
    @GetMapping("/admin/list")
    public Result<List<AnnualEvent>> getAllEvents() {
        try {
            List<AnnualEvent> result = eventService.getAllEvents();
            return Result.success(result);
        } catch (Exception e) {
            log.error("获取事件列表失败: {}", e.getMessage());
            return Result.error("获取事件列表失败");
        }
    }

    /**
     * 获取事件详情
     */
    @GetMapping("/{id}")
    public Result<AnnualEvent> getEventById(@PathVariable Integer id) {
        try {
            AnnualEvent event = eventService.getEventById(id);
            if (event == null) {
                return Result.error("事件不存在");
            }
            return Result.success(event);
        } catch (Exception e) {
            log.error("获取事件详情失败: {}", e.getMessage());
            return Result.error("获取事件详情失败");
        }
    }

    /**
     * 添加事件（后台）
     */
    @PostMapping
    public Result<String> addEvent(@RequestBody AnnualEvent event) {
        try {
            boolean success = eventService.addEvent(event);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加事件失败: {}", e.getMessage());
            return Result.error("添加事件失败");
        }
    }

    /**
     * 更新事件（后台）
     */
    @PutMapping("/{id}")
    public Result<String> updateEvent(@PathVariable Integer id, @RequestBody AnnualEvent event) {
        try {
            event.setId(id);
            boolean success = eventService.updateEvent(event);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新事件失败: {}", e.getMessage());
            return Result.error("更新事件失败");
        }
    }

    /**
     * 删除事件（后台）
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteEvent(@PathVariable Integer id) {
        try {
            boolean success = eventService.deleteEvent(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除事件失败: {}", e.getMessage());
            return Result.error("删除事件失败");
        }
    }

    /**
     * 获取所有年份列表（前台）
     */
    @GetMapping("/years")
    public Result<List<Integer>> getYears() {
        try {
            List<Integer> years = eventService.getYears();
            return Result.success(years);
        } catch (Exception e) {
            log.error("获取年份列表失败: {}", e.getMessage());
            return Result.error("获取年份列表失败");
        }
    }
}
