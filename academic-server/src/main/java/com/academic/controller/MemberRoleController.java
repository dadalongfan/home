package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.MemberRole;
import com.academic.service.MemberRoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 成员角色控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/member-roles")
public class MemberRoleController {

    @Autowired
    private MemberRoleService memberRoleService;

    /**
     * 获取所有角色
     *
     * @return 角色列表
     */
    @GetMapping("/list")
    public Result<List<MemberRole>> getAllRoles() {
        try {
            List<MemberRole> roles = memberRoleService.getAllRoles();
            return Result.success(roles);
        } catch (Exception e) {
            log.error("获取角色列表失败: {}", e.getMessage());
            return Result.error("获取角色列表失败");
        }
    }

    /**
     * 获取所有可见角色（前端展示用）
     *
     * @return 角色列表
     */
    @GetMapping("/visible")
    public Result<List<MemberRole>> getVisibleRoles() {
        try {
            List<MemberRole> roles = memberRoleService.getVisibleRoles();
            return Result.success(roles);
        } catch (Exception e) {
            log.error("获取可见角色列表失败: {}", e.getMessage());
            return Result.error("获取可见角色列表失败");
        }
    }

    /**
     * 根据ID获取角色
     *
     * @param id 角色ID
     * @return 角色详情
     */
    @GetMapping("/{id}")
    public Result<MemberRole> getRoleById(@PathVariable Integer id) {
        try {
            MemberRole role = memberRoleService.getRoleById(id);
            if (role == null) {
                return Result.error("角色不存在");
            }
            return Result.success(role);
        } catch (Exception e) {
            log.error("获取角色详情失败: {}", e.getMessage());
            return Result.error("获取角色详情失败");
        }
    }

    /**
     * 添加角色
     *
     * @param role 角色对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addRole(@RequestBody MemberRole role) {
        try {
            boolean success = memberRoleService.addRole(role);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加角色失败: {}", e.getMessage());
            return Result.error("添加角色失败: " + e.getMessage());
        }
    }

    /**
     * 更新角色
     *
     * @param id   角色ID
     * @param role 角色对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateRole(@PathVariable Integer id, @RequestBody MemberRole role) {
        try {
            role.setId(id);
            boolean success = memberRoleService.updateRole(role);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新角色失败: {}", e.getMessage());
            return Result.error("更新角色失败");
        }
    }

    /**
     * 删除角色
     *
     * @param id 角色ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteRole(@PathVariable Integer id) {
        try {
            boolean success = memberRoleService.deleteRole(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (RuntimeException e) {
            log.error("删除角色失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        } catch (Exception e) {
            log.error("删除角色失败: {}", e.getMessage());
            return Result.error("删除角色失败");
        }
    }

    /**
     * 批量更新角色排序
     *
     * @param roles 角色列表
     * @return 是否成功
     */
    @PutMapping("/sort")
    public Result<String> updateRolesSort(@RequestBody List<MemberRole> roles) {
        try {
            boolean success = memberRoleService.updateRolesSort(roles);
            return success ? Result.success("排序更新成功") : Result.error("排序更新失败");
        } catch (Exception e) {
            log.error("更新角色排序失败: {}", e.getMessage());
            return Result.error("更新角色排序失败");
        }
    }

    /**
     * 切换角色显示状态
     *
     * @param id        角色ID
     * @param isVisible 是否显示
     * @return 是否成功
     */
    @PutMapping("/{id}/visibility")
    public Result<String> toggleRoleVisibility(@PathVariable Integer id, @RequestParam Boolean isVisible) {
        try {
            boolean success = memberRoleService.toggleRoleVisibility(id, isVisible);
            return success ? Result.success("状态更新成功") : Result.error("状态更新失败");
        } catch (Exception e) {
            log.error("切换角色显示状态失败: {}", e.getMessage());
            return Result.error("切换角色显示状态失败");
        }
    }

    /**
     * 获取该角色下的成员数量
     *
     * @param roleId 角色ID
     * @return 成员数量
     */
    @GetMapping("/{roleId}/member-count")
    public Result<Map<String, Object>> getMemberCountByRole(@PathVariable Integer roleId) {
        try {
            long count = memberRoleService.getMemberCountByRole(roleId);
            return Result.success(Map.of("count", count));
        } catch (Exception e) {
            log.error("获取角色成员数量失败: {}", e.getMessage());
            return Result.error("获取角色成员数量失败");
        }
    }
}
