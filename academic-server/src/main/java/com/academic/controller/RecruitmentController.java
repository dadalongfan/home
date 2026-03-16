package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.Recruitment;
import com.academic.service.RecruitmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 招聘信息控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/recruitment")
public class RecruitmentController {

    @Autowired
    private RecruitmentService recruitmentService;

    /**
     * 获取所有招聘信息
     *
     * @return 招聘信息列表
     */
    @GetMapping("/list")
    public Result<List<Recruitment>> getAllRecruitments() {
        try {
            List<Recruitment> recruitments = recruitmentService.getAllRecruitments();
            return Result.success(recruitments);
        } catch (Exception e) {
            log.error("获取招聘信息列表失败: {}", e.getMessage());
            return Result.error("获取招聘信息列表失败");
        }
    }

    /**
     * 获取所有招聘信息（包括禁用的）
     *
     * @return 招聘信息列表
     */
    @GetMapping("/list/all")
    public Result<List<Recruitment>> getAllRecruitmentsWithDisabled() {
        try {
            List<Recruitment> recruitments = recruitmentService.getAllRecruitmentsWithDisabled();
            return Result.success(recruitments);
        } catch (Exception e) {
            log.error("获取招聘信息列表失败: {}", e.getMessage());
            return Result.error("获取招聘信息列表失败");
        }
    }

    /**
     * 根据ID获取招聘信息
     *
     * @param id 招聘信息ID
     * @return 招聘信息详情
     */
    @GetMapping("/{id}")
    public Result<Recruitment> getRecruitmentById(@PathVariable Integer id) {
        try {
            Recruitment recruitment = recruitmentService.getRecruitmentById(id);
            if (recruitment == null) {
                return Result.error("招聘信息不存在");
            }
            return Result.success(recruitment);
        } catch (Exception e) {
            log.error("获取招聘信息详情失败: {}", e.getMessage());
            return Result.error("获取招聘信息详情失败");
        }
    }

    /**
     * 添加招聘信息
     *
     * @param recruitment 招聘信息对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addRecruitment(@RequestBody Recruitment recruitment) {
        try {
            boolean success = recruitmentService.addRecruitment(recruitment);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加招聘信息失败: {}", e.getMessage());
            return Result.error("添加招聘信息失败");
        }
    }

    /**
     * 更新招聘信息
     *
     * @param id          招聘信息ID
     * @param recruitment 招聘信息对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateRecruitment(@PathVariable Integer id, @RequestBody Recruitment recruitment) {
        try {
            recruitment.setId(id);
            boolean success = recruitmentService.updateRecruitment(recruitment);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新招聘信息失败: {}", e.getMessage());
            return Result.error("更新招聘信息失败");
        }
    }

    /**
     * 删除招聘信息
     *
     * @param id 招聘信息ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteRecruitment(@PathVariable Integer id) {
        try {
            boolean success = recruitmentService.deleteRecruitment(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除招聘信息失败: {}", e.getMessage());
            return Result.error("删除招聘信息失败");
        }
    }

    /**
     * 根据类别获取招聘信息
     *
     * @param category 招聘信息类别
     * @return 招聘信息列表
     */
    @GetMapping("/category/{category}")
    public Result<List<Recruitment>> getRecruitmentsByCategory(@PathVariable String category) {
        try {
            List<Recruitment> recruitments = recruitmentService.getRecruitmentsByCategory(category);
            return Result.success(recruitments);
        } catch (Exception e) {
            log.error("获取招聘信息列表失败: {}", e.getMessage());
            return Result.error("获取招聘信息列表失败");
        }
    }
}