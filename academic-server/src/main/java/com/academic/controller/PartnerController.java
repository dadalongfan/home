package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.Partner;
import com.academic.service.PartnerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 合作伙伴控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/partners")
public class PartnerController {

    @Autowired
    private PartnerService partnerService;

    /**
     * 获取所有合作伙伴
     *
     * @return 合作伙伴列表
     */
    @GetMapping("/list")
    public Result<List<Partner>> getAllPartners() {
        try {
            List<Partner> partners = partnerService.getAllPartners();
            return Result.success(partners);
        } catch (Exception e) {
            log.error("获取合作伙伴列表失败: {}", e.getMessage());
            return Result.error("获取合作伙伴列表失败");
        }
    }

    /**
     * 获取所有合作伙伴（包括禁用的）
     *
     * @return 合作伙伴列表
     */
    @GetMapping("/list/all")
    public Result<List<Partner>> getAllPartnersWithDisabled() {
        try {
            List<Partner> partners = partnerService.getAllPartnersWithDisabled();
            return Result.success(partners);
        } catch (Exception e) {
            log.error("获取合作伙伴列表失败: {}", e.getMessage());
            return Result.error("获取合作伙伴列表失败");
        }
    }

    /**
     * 根据ID获取合作伙伴
     *
     * @param id 合作伙伴ID
     * @return 合作伙伴详情
     */
    @GetMapping("/{id}")
    public Result<Partner> getPartnerById(@PathVariable Integer id) {
        try {
            Partner partner = partnerService.getPartnerById(id);
            if (partner == null) {
                return Result.error("合作伙伴不存在");
            }
            return Result.success(partner);
        } catch (Exception e) {
            log.error("获取合作伙伴详情失败: {}", e.getMessage());
            return Result.error("获取合作伙伴详情失败");
        }
    }

    /**
     * 添加合作伙伴
     *
     * @param partner 合作伙伴对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addPartner(@RequestBody Partner partner) {
        try {
            boolean success = partnerService.addPartner(partner);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加合作伙伴失败: {}", e.getMessage());
            return Result.error("添加合作伙伴失败");
        }
    }

    /**
     * 更新合作伙伴
     *
     * @param id      合作伙伴ID
     * @param partner 合作伙伴对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updatePartner(@PathVariable Integer id, @RequestBody Partner partner) {
        try {
            partner.setId(id);
            boolean success = partnerService.updatePartner(partner);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新合作伙伴失败: {}", e.getMessage());
            return Result.error("更新合作伙伴失败");
        }
    }

    /**
     * 删除合作伙伴
     *
     * @param id 合作伙伴ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deletePartner(@PathVariable Integer id) {
        try {
            boolean success = partnerService.deletePartner(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除合作伙伴失败: {}", e.getMessage());
            return Result.error("删除合作伙伴失败");
        }
    }
}
