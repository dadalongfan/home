package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.Expertise;
import com.academic.service.ExpertiseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 专业能力控制器
 */
@Slf4j
@RestController
@RequestMapping("/expertise")
public class ExpertiseController {

    @Autowired
    private ExpertiseService expertiseService;

    /**
     * 获取启用的专业能力列表（前端展示用）
     */
    @GetMapping("/list")
    public Result<List<Expertise>> getActiveList() {
        try {
            List<Expertise> list = expertiseService.getActiveList();
            return Result.success(list);
        } catch (Exception e) {
            log.error("获取专业能力列表失败", e);
            return Result.error("获取专业能力列表失败");
        }
    }

    /**
     * 获取所有专业能力列表（后台管理用）
     */
    @GetMapping("/list/all")
    public Result<List<Expertise>> getAllList() {
        try {
            List<Expertise> list = expertiseService.getAllList();
            return Result.success(list);
        } catch (Exception e) {
            log.error("获取专业能力列表失败", e);
            return Result.error("获取专业能力列表失败");
        }
    }

    /**
     * 添加专业能力
     */
    @PostMapping
    public Result<Void> add(@RequestBody Expertise expertise) {
        try {
            expertiseService.save(expertise);
            return Result.success();
        } catch (Exception e) {
            log.error("添加专业能力失败", e);
            return Result.error("添加专业能力失败");
        }
    }

    /**
     * 更新专业能力
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Integer id, @RequestBody Expertise expertise) {
        try {
            expertise.setId(id);
            expertiseService.updateById(expertise);
            return Result.success();
        } catch (Exception e) {
            log.error("更新专业能力失败", e);
            return Result.error("更新专业能力失败");
        }
    }

    /**
     * 删除专业能力
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        try {
            expertiseService.removeById(id);
            return Result.success();
        } catch (Exception e) {
            log.error("删除专业能力失败", e);
            return Result.error("删除专业能力失败");
        }
    }
}
