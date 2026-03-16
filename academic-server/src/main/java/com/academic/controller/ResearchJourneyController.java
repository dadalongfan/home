package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.ResearchJourney;
import com.academic.service.ResearchJourneyService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 研究征途控制器
 *
 * @author ZhaoFeifan
 * @Date 2026/02/08
 */
@Slf4j
@RestController
@RequestMapping("/research-journeys")
@RequiredArgsConstructor
public class ResearchJourneyController {

    private final ResearchJourneyService journeyService;

    /**
     * 分页查询征途（前台）
     */
    @GetMapping("/page")
    public Result<IPage<ResearchJourney>> getJourneyPage(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        try {
            IPage<ResearchJourney> result = journeyService.getJourneyPage(page, pageSize);
            return Result.success(result);
        } catch (Exception e) {
            log.error("获取征途列表失败: {}", e.getMessage());
            return Result.error("获取征途列表失败");
        }
    }

    /**
     * 获取所有征途（后台）
     */
    @GetMapping("/list")
    public Result<List<ResearchJourney>> getAllJourneys() {
        try {
            List<ResearchJourney> result = journeyService.getAllJourneys();
            return Result.success(result);
        } catch (Exception e) {
            log.error("获取征途列表失败: {}", e.getMessage());
            return Result.error("获取征途列表失败");
        }
    }

    /**
     * 获取征途详情
     */
    @GetMapping("/{id}")
    public Result<ResearchJourney> getJourneyById(@PathVariable Integer id) {
        try {
            ResearchJourney journey = journeyService.getJourneyById(id);
            if (journey == null) {
                return Result.error("征途不存在");
            }
            return Result.success(journey);
        } catch (Exception e) {
            log.error("获取征途详情失败: {}", e.getMessage());
            return Result.error("获取征途详情失败");
        }
    }

    /**
     * 添加征途（后台）
     */
    @PostMapping
    public Result<String> addJourney(@RequestBody ResearchJourney journey) {
        try {
            boolean success = journeyService.addJourney(journey);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加征途失败: {}", e.getMessage());
            return Result.error("添加征途失败");
        }
    }

    /**
     * 更新征途（后台）
     */
    @PutMapping("/{id}")
    public Result<String> updateJourney(@PathVariable Integer id, @RequestBody ResearchJourney journey) {
        try {
            journey.setId(id);
            boolean success = journeyService.updateJourney(journey);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新征途失败: {}", e.getMessage());
            return Result.error("更新征途失败");
        }
    }

    /**
     * 删除征途（后台）
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteJourney(@PathVariable Integer id) {
        try {
            boolean success = journeyService.deleteJourney(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除征途失败: {}", e.getMessage());
            return Result.error("删除征途失败");
        }
    }
}
