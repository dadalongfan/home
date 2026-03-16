package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.Project;
import com.academic.mapper.ProjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 项目服务层
 *
 * @author Academic Team
 */
@Service
public class ProjectService {

    @Autowired
    private ProjectMapper projectMapper;

    /**
     * 获取所有项目
     *
     * @return 项目列表
     */
    public List<Project> getAllProjects() {
        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Project::getStatus, 1);
        wrapper.orderByDesc(Project::getStartDate);
        return projectMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取项目
     *
     * @param id 项目ID
     * @return 项目对象
     */
    public Project getProjectById(Integer id) {
        return projectMapper.selectById(id);
    }

    /**
     * 添加项目
     *
     * @param project 项目对象
     * @return 是否成功
     */
    public boolean addProject(Project project) {
        return projectMapper.insert(project) > 0;
    }

    /**
     * 更新项目
     *
     * @param project 项目对象
     * @return 是否成功
     */
    public boolean updateProject(Project project) {
        return projectMapper.updateById(project) > 0;
    }

    /**
     * 删除项目
     *
     * @param id 项目ID
     * @return 是否成功
     */
    public boolean deleteProject(Integer id) {
        return projectMapper.deleteById(id) > 0;
    }

    /**
     * 根据类型获取项目
     *
     * @param type 项目类型
     * @return 项目列表
     */
    public List<Project> getProjectsByType(String type) {
        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Project::getType, type);
        wrapper.eq(Project::getStatus, 1);
        wrapper.orderByDesc(Project::getStartDate);
        return projectMapper.selectList(wrapper);
    }

    /**
     * 获取所有项目（包括禁用的）
     *
     * @return 项目列表
     */
    public List<Project> getAllProjectsWithDisabled() {
        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Project::getStartDate);
        return projectMapper.selectList(wrapper);
    }
}
