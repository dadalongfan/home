package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.Member;
import com.academic.entity.MemberRole;
import com.academic.mapper.MemberMapper;
import com.academic.mapper.MemberRoleMapper;
import com.academic.utils.FileDeleteUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 成员服务层
 *
 * @author Academic Team
 */
@Service
public class MemberService {

    @Autowired
    private MemberMapper memberMapper;

    @Autowired
    private MemberRoleMapper memberRoleMapper;

    @Autowired
    private FileDeleteUtil fileDeleteUtil;

    /**
     * 填充成员的角色名称
     *
     * @param member 成员对象
     */
    private void fillRoleName(Member member) {
        if (member != null && member.getRoleId() != null) {
            MemberRole role = memberRoleMapper.selectById(member.getRoleId());
            if (role != null) {
                member.setRoleName(role.getName());
            }
        }
    }

    /**
     * 填充成员列表的角色名称
     *
     * @param members 成员列表
     */
    private void fillRoleNames(List<Member> members) {
        for (Member member : members) {
            fillRoleName(member);
        }
    }

    /**
     * 获取所有成员
     *
     * @return 成员列表
     */
    public List<Member> getAllMembers() {
        LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Member::getStatus, 1);
        wrapper.orderByAsc(Member::getId);
        List<Member> members = memberMapper.selectList(wrapper);
        fillRoleNames(members);
        return members;
    }

    /**
     * 根据角色ID获取成员
     *
     * @param roleId 角色ID
     * @return 成员列表
     */
    public List<Member> getMembersByRoleId(Integer roleId) {
        LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Member::getRoleId, roleId);
        wrapper.eq(Member::getStatus, 1);
        wrapper.orderByAsc(Member::getId);
        List<Member> members = memberMapper.selectList(wrapper);
        fillRoleNames(members);
        return members;
    }

    /**
     * 根据ID获取成员
     *
     * @param id 成员ID
     * @return 成员对象
     */
    public Member getMemberById(Integer id) {
        Member member = memberMapper.selectById(id);
        fillRoleName(member);
        return member;
    }

    /**
     * 添加成员
     *
     * @param member 成员对象
     * @return 是否成功
     */
    public boolean addMember(Member member) {
        return memberMapper.insert(member) > 0;
    }

    /**
     * 更新成员
     *
     * @param member 成员对象
     * @return 是否成功
     */
    public boolean updateMember(Member member) {
        // 先获取旧的成员记录，用于删除旧头像
        Member oldMember = memberMapper.selectById(member.getId());
        if (oldMember != null && oldMember.getAvatarUrl() != null) {
            // 如果头像URL发生了变化，删除旧头像
            if (!oldMember.getAvatarUrl().equals(member.getAvatarUrl())) {
                fileDeleteUtil.deleteFileByUrl(oldMember.getAvatarUrl());
            }
        }
        return memberMapper.updateById(member) > 0;
    }

    /**
     * 删除成员
     *
     * @param id 成员ID
     * @return 是否成功
     */
    public boolean deleteMember(Integer id) {
        // 先获取成员记录，用于删除头像
        Member member = memberMapper.selectById(id);
        if (member != null && member.getAvatarUrl() != null) {
            // 删除本地头像文件
            fileDeleteUtil.deleteFileByUrl(member.getAvatarUrl());
        }
        return memberMapper.deleteById(id) > 0;
    }

    /**
     * 获取指导教师
     *
     * @return 指导教师列表
     */
    public List<Member> getSupervisors() {
        // 获取指导教师角色ID
        LambdaQueryWrapper<MemberRole> roleWrapper = new LambdaQueryWrapper<>();
        roleWrapper.eq(MemberRole::getName, "指导教师");
        roleWrapper.eq(MemberRole::getStatus, 1);
        MemberRole role = memberRoleMapper.selectOne(roleWrapper);

        if (role != null) {
            return getMembersByRoleId(role.getId());
        }
        return List.of();
    }

    /**
     * 获取专任教师
     *
     * @return 专任教师列表
     */
    public List<Member> getFullTimeTeachers() {
        // 获取专任教师角色ID
        LambdaQueryWrapper<MemberRole> roleWrapper = new LambdaQueryWrapper<>();
        roleWrapper.eq(MemberRole::getName, "专任教师");
        roleWrapper.eq(MemberRole::getStatus, 1);
        MemberRole role = memberRoleMapper.selectOne(roleWrapper);

        if (role != null) {
            return getMembersByRoleId(role.getId());
        }
        return List.of();
    }

    /**
     * 获取在读研究生
     *
     * @return 研究生列表
     */
    public List<Member> getCurrentGraduates() {
        // 获取研究生角色ID
        LambdaQueryWrapper<MemberRole> roleWrapper = new LambdaQueryWrapper<>();
        roleWrapper.eq(MemberRole::getName, "研究生");
        roleWrapper.eq(MemberRole::getStatus, 1);
        MemberRole role = memberRoleMapper.selectOne(roleWrapper);

        if (role != null) {
            LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Member::getRoleId, role.getId());
            wrapper.eq(Member::getIsGraduated, false);
            wrapper.eq(Member::getStatus, 1);
            wrapper.orderByDesc(Member::getEnrollmentYear);
            List<Member> members = memberMapper.selectList(wrapper);
            fillRoleNames(members);
            return members;
        }
        return List.of();
    }

    /**
     * 获取毕业生
     *
     * @return 毕业生列表
     */
    public List<Member> getGraduatedStudents() {
        LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Member::getIsGraduated, true);
        wrapper.eq(Member::getStatus, 1);
        wrapper.orderByDesc(Member::getEnrollmentYear);
        List<Member> members = memberMapper.selectList(wrapper);
        fillRoleNames(members);
        return members;
    }

    /**
     * 按角色分组获取成员
     *
     * @return 按角色分组的成员列表
     */
    public List<Member> getMembersByRoleOrder() {
        // 获取所有可见角色
        LambdaQueryWrapper<MemberRole> roleWrapper = new LambdaQueryWrapper<>();
        roleWrapper.eq(MemberRole::getStatus, 1);
        roleWrapper.eq(MemberRole::getIsVisible, true);
        roleWrapper.orderByAsc(MemberRole::getSortOrder);
        List<MemberRole> roles = memberRoleMapper.selectList(roleWrapper);

        // 获取所有成员
        LambdaQueryWrapper<Member> memberWrapper = new LambdaQueryWrapper<>();
        memberWrapper.eq(Member::getStatus, 1);
        List<Member> allMembers = memberMapper.selectList(memberWrapper);

        // 按角色排序
        return allMembers.stream()
                .sorted((m1, m2) -> {
                    int sort1 = getRoleSortOrder(roles, m1.getRoleId());
                    int sort2 = getRoleSortOrder(roles, m2.getRoleId());
                    if (sort1 != sort2) {
                        return sort1 - sort2;
                    }
                    // 同角色内按入学年份排序
                    if (m1.getEnrollmentYear() != null && m2.getEnrollmentYear() != null) {
                        return m2.getEnrollmentYear() - m1.getEnrollmentYear();
                    }
                    return 0;
                })
                .peek(this::fillRoleName)
                .collect(Collectors.toList());
    }

    /**
     * 获取角色的排序顺序
     *
     * @param roles  角色列表
     * @param roleId 角色ID
     * @return 排序顺序
     */
    private int getRoleSortOrder(List<MemberRole> roles, Integer roleId) {
        if (roleId == null) return Integer.MAX_VALUE;
        return roles.stream()
                .filter(r -> r.getId().equals(roleId))
                .findFirst()
                .map(MemberRole::getSortOrder)
                .orElse(Integer.MAX_VALUE);
    }
}
