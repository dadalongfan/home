package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.Project;
import com.academic.service.ProjectService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 项目控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    /**
     * 获取所有项目
     *
     * @return 项目列表
     */
    @GetMapping("/list")
    public Result<List<Project>> getAllProjects() {
        try {
            List<Project> projects = projectService.getAllProjects();
            return Result.success(projects);
        } catch (Exception e) {
            log.error("获取项目列表失败: {}", e.getMessage());
            return Result.error("获取项目列表失败");
        }
    }

    /**
     * 获取所有项目（包括禁用的）
     *
     * @return 项目列表
     */
    @GetMapping("/list/all")
    public Result<List<Project>> getAllProjectsWithDisabled() {
        try {
            List<Project> projects = projectService.getAllProjectsWithDisabled();
            return Result.success(projects);
        } catch (Exception e) {
            log.error("获取项目列表失败: {}", e.getMessage());
            return Result.error("获取项目列表失败");
        }
    }

    /**
     * 根据ID获取项目
     *
     * @param id 项目ID
     * @return 项目详情
     */
    @GetMapping("/{id}")
    public Result<Project> getProjectById(@PathVariable Integer id) {
        try {
            Project project = projectService.getProjectById(id);
            if (project == null) {
                return Result.error("项目不存在");
            }
            return Result.success(project);
        } catch (Exception e) {
            log.error("获取项目详情失败: {}", e.getMessage());
            return Result.error("获取项目详情失败");
        }
    }

    /**
     * 添加项目
     *
     * @param project 项目对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addProject(@RequestBody Project project) {
        try {
            boolean success = projectService.addProject(project);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加项目失败: {}", e.getMessage());
            return Result.error("添加项目失败");
        }
    }

    /**
     * 更新项目
     *
     * @param id      项目ID
     * @param project 项目对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateProject(@PathVariable Integer id, @RequestBody Project project) {
        try {
            project.setId(id);
            boolean success = projectService.updateProject(project);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新项目失败: {}", e.getMessage());
            return Result.error("更新项目失败");
        }
    }

    /**
     * 删除项目
     *
     * @param id 项目ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteProject(@PathVariable Integer id) {
        try {
            boolean success = projectService.deleteProject(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除项目失败: {}", e.getMessage());
            return Result.error("删除项目失败");
        }
    }

    /**
     * 根据类型获取项目
     *
     * @param type 项目类型
     * @return 项目列表
     */
    @GetMapping("/type/{type}")
    public Result<List<Project>> getProjectsByType(@PathVariable String type) {
        try {
            List<Project> projects = projectService.getProjectsByType(type);
            return Result.success(projects);
        } catch (Exception e) {
            log.error("获取项目列表失败: {}", e.getMessage());
            return Result.error("获取项目列表失败");
        }
    }
}
