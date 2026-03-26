package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.CollaborationArea;
import com.academic.service.CollaborationAreaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 合作领域控制器
 */
@Slf4j
@RestController
@RequestMapping("/collaboration-areas")
public class CollaborationAreaController {

    @Autowired
    private CollaborationAreaService collaborationAreaService;

    /**
     * 获取显示的合作领域列表（前端展示用）
     */
    @GetMapping("/list")
    public Result<List<CollaborationArea>> getVisibleList() {
        try {
            List<CollaborationArea> list = collaborationAreaService.getVisibleList();
            return Result.success(list);
        } catch (Exception e) {
            log.error("获取合作领域列表失败", e);
            return Result.error("获取合作领域列表失败");
        }
    }

    /**
     * 获取所有合作领域列表（后台管理用）
     */
    @GetMapping("/list/all")
    public Result<List<CollaborationArea>> getAllList() {
        try {
            List<CollaborationArea> list = collaborationAreaService.getAllList();
            return Result.success(list);
        } catch (Exception e) {
            log.error("获取合作领域列表失败", e);
            return Result.error("获取合作领域列表失败");
        }
    }

    /**
     * 添加合作领域
     */
    @PostMapping
    public Result<Void> add(@RequestBody CollaborationArea collaborationArea) {
        try {
            collaborationAreaService.save(collaborationArea);
            return Result.success();
        } catch (Exception e) {
            log.error("添加合作领域失败", e);
            return Result.error("添加合作领域失败");
        }
    }

    /**
     * 更新合作领域
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody CollaborationArea collaborationArea) {
        try {
            collaborationArea.setId(id);
            collaborationAreaService.updateById(collaborationArea);
            return Result.success();
        } catch (Exception e) {
            log.error("更新合作领域失败", e);
            return Result.error("更新合作领域失败");
        }
    }

    /**
     * 删除合作领域
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        try {
            collaborationAreaService.removeById(id);
            return Result.success();
        } catch (Exception e) {
            log.error("删除合作领域失败", e);
            return Result.error("删除合作领域失败");
        }
    }
}
