package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.Member;
import com.academic.service.MemberService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 成员控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    /**
     * 获取所有成员
     *
     * @return 成员列表
     */
    @GetMapping("/list")
    public Result<List<Member>> getAllMembers() {
        try {
            List<Member> members = memberService.getAllMembers();
            return Result.success(members);
        } catch (Exception e) {
            log.error("获取成员列表失败: {}", e.getMessage());
            return Result.error("获取成员列表失败");
        }
    }

    /**
     * 根据角色ID获取成员
     *
     * @param roleId 角色ID
     * @return 成员列表
     */
    @GetMapping("/role/{roleId}")
    public Result<List<Member>> getMembersByRoleId(@PathVariable Integer roleId) {
        try {
            List<Member> members = memberService.getMembersByRoleId(roleId);
            return Result.success(members);
        } catch (Exception e) {
            log.error("获取成员列表失败: {}", e.getMessage());
            return Result.error("获取成员列表失败");
        }
    }

    /**
     * 按角色排序获取所有成员
     *
     * @return 成员列表
     */
    @GetMapping("/list/by-role")
    public Result<List<Member>> getMembersByRoleOrder() {
        try {
            List<Member> members = memberService.getMembersByRoleOrder();
            return Result.success(members);
        } catch (Exception e) {
            log.error("获取成员列表失败: {}", e.getMessage());
            return Result.error("获取成员列表失败");
        }
    }

    /**
     * 根据ID获取成员
     *
     * @param id 成员ID
     * @return 成员详情
     */
    @GetMapping("/{id}")
    public Result<Member> getMemberById(@PathVariable Integer id) {
        try {
            Member member = memberService.getMemberById(id);
            if (member == null) {
                return Result.error("成员不存在");
            }
            return Result.success(member);
        } catch (Exception e) {
            log.error("获取成员详情失败: {}", e.getMessage());
            return Result.error("获取成员详情失败");
        }
    }

    /**
     * 添加成员
     *
     * @param member 成员对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addMember(@RequestBody Member member) {
        try {
            boolean success = memberService.addMember(member);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加成员失败: {}", e.getMessage());
            return Result.error("添加成员失败");
        }
    }

    /**
     * 更新成员
     *
     * @param id     成员ID
     * @param member 成员对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateMember(@PathVariable Integer id, @RequestBody Member member) {
        try {
            member.setId(id);
            boolean success = memberService.updateMember(member);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新成员失败: {}", e.getMessage());
            return Result.error("更新成员失败");
        }
    }

    /**
     * 删除成员
     *
     * @param id 成员ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteMember(@PathVariable Integer id) {
        try {
            boolean success = memberService.deleteMember(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除成员失败: {}", e.getMessage());
            return Result.error("删除成员失败");
        }
    }

    /**
     * 获取指导教师
     *
     * @return 指导教师列表
     */
    @GetMapping("/supervisors")
    public Result<List<Member>> getSupervisors() {
        try {
            List<Member> members = memberService.getSupervisors();
            return Result.success(members);
        } catch (Exception e) {
            log.error("获取指导教师失败: {}", e.getMessage());
            return Result.error("获取指导教师失败");
        }
    }

    /**
     * 获取专任教师
     *
     * @return 专任教师列表
     */
    @GetMapping("/teachers")
    public Result<List<Member>> getFullTimeTeachers() {
        try {
            List<Member> members = memberService.getFullTimeTeachers();
            return Result.success(members);
        } catch (Exception e) {
            log.error("获取专任教师失败: {}", e.getMessage());
            return Result.error("获取专任教师失败");
        }
    }

    /**
     * 获取在读研究生
     *
     * @return 研究生列表
     */
    @GetMapping("/graduates/current")
    public Result<List<Member>> getCurrentGraduates() {
        try {
            List<Member> members = memberService.getCurrentGraduates();
            return Result.success(members);
        } catch (Exception e) {
            log.error("获取研究生失败: {}", e.getMessage());
            return Result.error("获取研究生失败");
        }
    }

    /**
     * 获取毕业生
     *
     * @return 毕业生列表
     */
    @GetMapping("/graduates/completed")
    public Result<List<Member>> getGraduatedStudents() {
        try {
            List<Member> members = memberService.getGraduatedStudents();
            return Result.success(members);
        } catch (Exception e) {
            log.error("获取毕业生失败: {}", e.getMessage());
            return Result.error("获取毕业生失败");
        }
    }
}
