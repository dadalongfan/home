package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.Patent;
import com.academic.service.PatentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 专利控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/patents")
public class PatentController {

    @Autowired
    private PatentService patentService;

    /**
     * 获取所有专利
     *
     * @return 专利列表
     */
    @GetMapping("/list")
    public Result<List<Patent>> getAllPatents() {
        try {
            List<Patent> patents = patentService.getAllPatents();
            return Result.success(patents);
        } catch (Exception e) {
            log.error("获取专利列表失败: {}", e.getMessage());
            return Result.error("获取专利列表失败");
        }
    }

    /**
     * 获取所有专利（包括禁用的）
     *
     * @return 专利列表
     */
    @GetMapping("/list/all")
    public Result<List<Patent>> getAllPatentsWithDisabled() {
        try {
            List<Patent> patents = patentService.getAllPatentsWithDisabled();
            return Result.success(patents);
        } catch (Exception e) {
            log.error("获取专利列表失败: {}", e.getMessage());
            return Result.error("获取专利列表失败");
        }
    }

    /**
     * 根据ID获取专利
     *
     * @param id 专利ID
     * @return 专利详情
     */
    @GetMapping("/{id}")
    public Result<Patent> getPatentById(@PathVariable Integer id) {
        try {
            Patent patent = patentService.getPatentById(id);
            if (patent == null) {
                return Result.error("专利不存在");
            }
            return Result.success(patent);
        } catch (Exception e) {
            log.error("获取专利详情失败: {}", e.getMessage());
            return Result.error("获取专利详情失败");
        }
    }

    /**
     * 添加专利
     *
     * @param patent 专利对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addPatent(@RequestBody Patent patent) {
        try {
            boolean success = patentService.addPatent(patent);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加专利失败: {}", e.getMessage());
            return Result.error("添加专利失败");
        }
    }

    /**
     * 更新专利
     *
     * @param id     专利ID
     * @param patent 专利对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updatePatent(@PathVariable Integer id, @RequestBody Patent patent) {
        try {
            patent.setId(id);
            boolean success = patentService.updatePatent(patent);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新专利失败: {}", e.getMessage());
            return Result.error("更新专利失败");
        }
    }

    /**
     * 删除专利
     *
     * @param id 专利ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deletePatent(@PathVariable Integer id) {
        try {
            boolean success = patentService.deletePatent(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除专利失败: {}", e.getMessage());
            return Result.error("删除专利失败");
        }
    }
}
