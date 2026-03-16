package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.ResearchDirection;
import com.academic.service.ResearchDirectionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 研究方向控制器
 */
@Slf4j
@RestController
@RequestMapping("/research-directions")
public class ResearchDirectionController {

    @Autowired
    private ResearchDirectionService researchDirectionService;

    /**
     * 获取启用的研究方向列表（前端展示用）
     */
    @GetMapping("/list")
    public Result<List<ResearchDirection>> getActiveList() {
        try {
            List<ResearchDirection> list = researchDirectionService.getActiveList();
            return Result.success(list);
        } catch (Exception e) {
            log.error("获取研究方向列表失败", e);
            return Result.error("获取研究方向列表失败");
        }
    }

    /**
     * 获取所有研究方向列表（后台管理用）
     */
    @GetMapping("/list/all")
    public Result<List<ResearchDirection>> getAllList() {
        try {
            List<ResearchDirection> list = researchDirectionService.getAllList();
            return Result.success(list);
        } catch (Exception e) {
            log.error("获取研究方向列表失败", e);
            return Result.error("获取研究方向列表失败");
        }
    }

    /**
     * 添加研究方向
     */
    @PostMapping
    public Result<Void> add(@RequestBody ResearchDirection researchDirection) {
        try {
            researchDirectionService.save(researchDirection);
            return Result.success();
        } catch (Exception e) {
            log.error("添加研究方向失败", e);
            return Result.error("添加研究方向失败");
        }
    }

    /**
     * 更新研究方向
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Integer id, @RequestBody ResearchDirection researchDirection) {
        try {
            researchDirection.setId(id);
            researchDirectionService.updateById(researchDirection);
            return Result.success();
        } catch (Exception e) {
            log.error("更新研究方向失败", e);
            return Result.error("更新研究方向失败");
        }
    }

    /**
     * 删除研究方向
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        try {
            researchDirectionService.removeById(id);
            return Result.success();
        } catch (Exception e) {
            log.error("删除研究方向失败", e);
            return Result.error("删除研究方向失败");
        }
    }
}
