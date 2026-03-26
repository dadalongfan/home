package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.Member;
import com.academic.entity.MemberRole;
import com.academic.mapper.MemberMapper;
import com.academic.mapper.MemberRoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 成员角色服务层
 *
 * @author Academic Team
 */
@Service
public class MemberRoleService {

    @Autowired
    private MemberRoleMapper memberRoleMapper;

    @Autowired
    private MemberMapper memberMapper;

    /**
     * 获取所有角色（按排序顺序）
     *
     * @return 角色列表
     */
    public List<MemberRole> getAllRoles() {
        LambdaQueryWrapper<MemberRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MemberRole::getStatus, 1);
        wrapper.orderByAsc(MemberRole::getSortOrder);
        return memberRoleMapper.selectList(wrapper);
    }

    /**
     * 获取所有可见角色（按排序顺序）
     *
     * @return 角色列表
     */
    public List<MemberRole> getVisibleRoles() {
        LambdaQueryWrapper<MemberRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MemberRole::getStatus, 1);
        wrapper.eq(MemberRole::getIsVisible, true);
        wrapper.orderByAsc(MemberRole::getSortOrder);
        return memberRoleMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取角色
     *
     * @param id 角色ID
     * @return 角色对象
     */
    public MemberRole getRoleById(Integer id) {
        return memberRoleMapper.selectById(id);
    }

    /**
     * 添加角色
     *
     * @param role 角色对象
     * @return 是否成功
     */
    public boolean addRole(MemberRole role) {
        // 如果没有设置排序，默认放到最后
        if (role.getSortOrder() == null) {
            LambdaQueryWrapper<MemberRole> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(MemberRole::getStatus, 1);
            long count = memberRoleMapper.selectCount(wrapper);
            role.setSortOrder((int) count + 1);
        }
        // 默认显示
        if (role.getIsVisible() == null) {
            role.setIsVisible(true);
        }
        // 默认不可点击
        if (role.getIsClickable() == null) {
            role.setIsClickable(false);
        }
        // 默认启用
        if (role.getStatus() == null) {
            role.setStatus(1);
        }
        return memberRoleMapper.insert(role) > 0;
    }

    /**
     * 更新角色
     *
     * @param role 角色对象
     * @return 是否成功
     */
    public boolean updateRole(MemberRole role) {
        return memberRoleMapper.updateById(role) > 0;
    }

    /**
     * 删除角色
     *
     * @param id 角色ID
     * @return 是否成功
     */
    public boolean deleteRole(Integer id) {
        // 检查该角色下是否有成员
        LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Member::getRoleId, id);
        long count = memberMapper.selectCount(wrapper);
        if (count > 0) {
            throw new RuntimeException("该角色下存在成员，无法删除");
        }
        return memberRoleMapper.deleteById(id) > 0;
    }

    /**
     * 批量更新角色排序
     *
     * @param roles 角色列表（包含id和sortOrder）
     * @return 是否成功
     */
    public boolean updateRolesSort(List<MemberRole> roles) {
        for (MemberRole role : roles) {
            MemberRole updateRole = new MemberRole();
            updateRole.setId(role.getId());
            updateRole.setSortOrder(role.getSortOrder());
            memberRoleMapper.updateById(updateRole);
        }
        return true;
    }

    /**
     * 切换角色显示状态
     *
     * @param id 角色ID
     * @param isVisible 是否显示
     * @return 是否成功
     */
    public boolean toggleRoleVisibility(Integer id, Boolean isVisible) {
        MemberRole role = new MemberRole();
        role.setId(id);
        role.setIsVisible(isVisible);
        return memberRoleMapper.updateById(role) > 0;
    }

    /**
     * 获取该角色下的成员数量
     *
     * @param roleId 角色ID
     * @return 成员数量
     */
    public long getMemberCountByRole(Integer roleId) {
        LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Member::getRoleId, roleId);
        return memberMapper.selectCount(wrapper);
    }
}
