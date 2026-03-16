package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.LeaderEducation;
import com.academic.entity.LeaderInfo;
import com.academic.entity.LeaderWorkExperience;
import com.academic.service.LeaderEducationService;
import com.academic.service.LeaderInfoService;
import com.academic.service.LeaderWorkExperienceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 负责人信息Controller
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/leader")
public class LeaderController {

    @Autowired
    private LeaderInfoService leaderInfoService;

    @Autowired
    private LeaderEducationService leaderEducationService;

    @Autowired
    private LeaderWorkExperienceService leaderWorkExperienceService;

    /**
     * 获取负责人基本信息
     *
     * @return 负责人基本信息
     */
    @GetMapping("/info")
    public Result<LeaderInfo> getLeaderInfo() {
        try {
            // 假设只有一个负责人，获取第一个
            List<LeaderInfo> leaderList = leaderInfoService.list();
            LeaderInfo leaderInfo = leaderList.isEmpty() ? null : leaderList.get(0);
            return Result.success(leaderInfo);
        } catch (Exception e) {
            log.error("获取负责人信息失败: {}", e.getMessage());
            return Result.error("获取负责人信息失败");
        }
    }

    /**
     * 获取负责人教育经历
     *
     * @param leaderId 负责人ID
     * @return 教育经历列表
     */
    @GetMapping("/education")
    public Result<List<LeaderEducation>> getLeaderEducation(@RequestParam(defaultValue = "1") Integer leaderId) {
        try {
            List<LeaderEducation> educationList = leaderEducationService.getByLeaderId(leaderId);
            return Result.success(educationList);
        } catch (Exception e) {
            log.error("获取负责人教育经历失败: {}", e.getMessage());
            return Result.error("获取负责人教育经历失败");
        }
    }

    /**
     * 获取负责人工作经历
     *
     * @param leaderId 负责人ID
     * @return 工作经历列表
     */
    @GetMapping("/work-experience")
    public Result<List<LeaderWorkExperience>> getLeaderWorkExperience(@RequestParam(defaultValue = "1") Integer leaderId) {
        try {
            List<LeaderWorkExperience> workExperienceList = leaderWorkExperienceService.getByLeaderId(leaderId);
            return Result.success(workExperienceList);
        } catch (Exception e) {
            log.error("获取负责人工作经历失败: {}", e.getMessage());
            return Result.error("获取负责人工作经历失败");
        }
    }

    /**
     * 获取负责人完整信息（包括基本信息、教育经历、工作经历）
     *
     * @return 负责人完整信息
     */
    @GetMapping("/full-info")
    public Result<Map<String, Object>> getLeaderFullInfo() {
        try {
            // 获取负责人基本信息
            List<LeaderInfo> leaderList = leaderInfoService.list();
            LeaderInfo leaderInfo = leaderList.isEmpty() ? null : leaderList.get(0);
            Integer leaderId = leaderInfo != null ? leaderInfo.getId() : 1;

            // 获取教育经历和工作经历
            List<LeaderEducation> educationList = leaderEducationService.getByLeaderId(leaderId);
            List<LeaderWorkExperience> workExperienceList = leaderWorkExperienceService.getByLeaderId(leaderId);

            // 组装完整信息
            Map<String, Object> fullInfo = Map.of(
                    "info", leaderInfo,
                    "education", educationList,
                    "workExperience", workExperienceList
            );

            return Result.success(fullInfo);
        } catch (Exception e) {
            log.error("获取负责人完整信息失败: {}", e.getMessage());
            return Result.error("获取负责人完整信息失败");
        }
    }

    /**
     * 更新负责人信息
     *
     * @param leaderInfo 负责人信息
     * @return 更新结果
     */
    @PutMapping
    public Result<String> updateLeaderInfo(@RequestBody LeaderInfo leaderInfo) {
        try {
            boolean success = leaderInfoService.saveOrUpdate(leaderInfo);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新负责人信息失败: {}", e.getMessage());
            return Result.error("更新负责人信息失败");
        }
    }

    /**
     * 保存或更新教育经历
     *
     * @param education 教育经历
     * @return 操作结果
     */
    @PostMapping("/education")
    public Result<String> saveOrUpdateEducation(@RequestBody LeaderEducation education) {
        try {
            boolean success = leaderEducationService.saveOrUpdate(education);
            return success ? Result.success("操作成功") : Result.error("操作失败");
        } catch (Exception e) {
            log.error("保存教育经历失败: {}", e.getMessage());
            return Result.error("保存教育经历失败");
        }
    }

    /**
     * 保存或更新工作经历
     *
     * @param workExperience 工作经历
     * @return 操作结果
     */
    @PostMapping("/work-experience")
    public Result<String> saveOrUpdateWorkExperience(@RequestBody LeaderWorkExperience workExperience) {
        try {
            boolean success = leaderWorkExperienceService.saveOrUpdate(workExperience);
            return success ? Result.success("操作成功") : Result.error("操作失败");
        } catch (Exception e) {
            log.error("保存工作经历失败: {}", e.getMessage());
            return Result.error("保存工作经历失败");
        }
    }

    /**
     * 删除教育经历
     *
     * @param id 教育经历ID
     * @return 删除结果
     */
    @DeleteMapping("/education/{id}")
    public Result<String> deleteEducation(@PathVariable Integer id) {
        try {
            boolean success = leaderEducationService.removeById(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除教育经历失败: {}", e.getMessage());
            return Result.error("删除教育经历失败");
        }
    }

    /**
     * 删除工作经历
     *
     * @param id 工作经历ID
     * @return 删除结果
     */
    @DeleteMapping("/work-experience/{id}")
    public Result<String> deleteWorkExperience(@PathVariable Integer id) {
        try {
            boolean success = leaderWorkExperienceService.removeById(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除工作经历失败: {}", e.getMessage());
            return Result.error("删除工作经历失败");
        }
    }
}
