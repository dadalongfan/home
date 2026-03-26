package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.PartnerIntro;
import com.academic.service.PartnerIntroService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 合作介绍控制器
 */
@Slf4j
@RestController
@RequestMapping("/partner-intro")
public class PartnerIntroController {

    @Autowired
    private PartnerIntroService partnerIntroService;

    /**
     * 获取显示的合作介绍（前端展示用）
     */
    @GetMapping("/info")
    public Result<PartnerIntro> getVisibleOne() {
        try {
            PartnerIntro intro = partnerIntroService.getVisibleOne();
            return Result.success(intro);
        } catch (Exception e) {
            log.error("获取合作介绍失败", e);
            return Result.error("获取合作介绍失败");
        }
    }

    /**
     * 获取所有合作介绍（后台管理用）
     */
    @GetMapping("/list")
    public Result<List<PartnerIntro>> getAllList() {
        try {
            List<PartnerIntro> list = partnerIntroService.list();
            return Result.success(list);
        } catch (Exception e) {
            log.error("获取合作介绍列表失败", e);
            return Result.error("获取合作介绍列表失败");
        }
    }

    /**
     * 添加合作介绍
     */
    @PostMapping
    public Result<Void> add(@RequestBody PartnerIntro partnerIntro) {
        try {
            partnerIntroService.save(partnerIntro);
            return Result.success();
        } catch (Exception e) {
            log.error("添加合作介绍失败", e);
            return Result.error("添加合作介绍失败");
        }
    }

    /**
     * 更新合作介绍
     */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody PartnerIntro partnerIntro) {
        try {
            partnerIntro.setId(id);
            partnerIntroService.updateById(partnerIntro);
            return Result.success();
        } catch (Exception e) {
            log.error("更新合作介绍失败", e);
            return Result.error("更新合作介绍失败");
        }
    }

    /**
     * 删除合作介绍
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        try {
            partnerIntroService.removeById(id);
            return Result.success();
        } catch (Exception e) {
            log.error("删除合作介绍失败", e);
            return Result.error("删除合作介绍失败");
        }
    }
}
