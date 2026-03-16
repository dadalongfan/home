package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.Honor;
import com.academic.service.HonorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 荣誉控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/honors")
public class HonorController {

    @Autowired
    private HonorService honorService;

    /**
     * 获取所有荣誉
     *
     * @return 荣誉列表
     */
    @GetMapping("/list")
    public Result<List<Honor>> getAllHonors() {
        try {
            List<Honor> honors = honorService.getAllHonors();
            return Result.success(honors);
        } catch (Exception e) {
            log.error("获取荣誉列表失败: {}", e.getMessage());
            return Result.error("获取荣誉列表失败");
        }
    }

    /**
     * 获取所有荣誉（包括禁用的）
     *
     * @return 荣誉列表
     */
    @GetMapping("/list/all")
    public Result<List<Honor>> getAllHonorsWithDisabled() {
        try {
            List<Honor> honors = honorService.getAllHonorsWithDisabled();
            return Result.success(honors);
        } catch (Exception e) {
            log.error("获取荣誉列表失败: {}", e.getMessage());
            return Result.error("获取荣誉列表失败");
        }
    }

    /**
     * 根据ID获取荣誉
     *
     * @param id 荣誉ID
     * @return 荣誉详情
     */
    @GetMapping("/{id}")
    public Result<Honor> getHonorById(@PathVariable Integer id) {
        try {
            Honor honor = honorService.getHonorById(id);
            if (honor == null) {
                return Result.error("荣誉不存在");
            }
            return Result.success(honor);
        } catch (Exception e) {
            log.error("获取荣誉详情失败: {}", e.getMessage());
            return Result.error("获取荣誉详情失败");
        }
    }

    /**
     * 添加荣誉
     *
     * @param honor 荣誉对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addHonor(@RequestBody Honor honor) {
        try {
            boolean success = honorService.addHonor(honor);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加荣誉失败: {}", e.getMessage());
            return Result.error("添加荣誉失败");
        }
    }

    /**
     * 更新荣誉
     *
     * @param id    荣誉ID
     * @param honor 荣誉对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateHonor(@PathVariable Integer id, @RequestBody Honor honor) {
        try {
            honor.setId(id);
            boolean success = honorService.updateHonor(honor);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新荣誉失败: {}", e.getMessage());
            return Result.error("更新荣誉失败");
        }
    }

    /**
     * 删除荣誉
     *
     * @param id 荣誉ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteHonor(@PathVariable Integer id) {
        try {
            boolean success = honorService.deleteHonor(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除荣誉失败: {}", e.getMessage());
            return Result.error("删除荣誉失败");
        }
    }
}
