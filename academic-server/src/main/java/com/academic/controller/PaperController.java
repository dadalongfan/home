package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.Paper;
import com.academic.service.PaperService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 论文控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/papers")
public class PaperController {

    @Autowired
    private PaperService paperService;

    /**
     * 获取所有论文
     *
     * @return 论文列表
     */
    @GetMapping("/list")
    public Result<List<Paper>> getAllPapers() {
        try {
            List<Paper> papers = paperService.getAllPapers();
            return Result.success(papers);
        } catch (Exception e) {
            log.error("获取论文列表失败: {}", e.getMessage());
            return Result.error("获取论文列表失败");
        }
    }

    /**
     * 获取所有论文（包括禁用的）
     *
     * @return 论文列表
     */
    @GetMapping("/list/all")
    public Result<List<Paper>> getAllPapersWithDisabled() {
        try {
            List<Paper> papers = paperService.getAllPapersWithDisabled();
            return Result.success(papers);
        } catch (Exception e) {
            log.error("获取论文列表失败: {}", e.getMessage());
            return Result.error("获取论文列表失败");
        }
    }

    /**
     * 根据ID获取论文
     *
     * @param id 论文ID
     * @return 论文详情
     */
    @GetMapping("/{id}")
    public Result<Paper> getPaperById(@PathVariable Integer id) {
        try {
            Paper paper = paperService.getPaperById(id);
            if (paper == null) {
                return Result.error("论文不存在");
            }
            return Result.success(paper);
        } catch (Exception e) {
            log.error("获取论文详情失败: {}", e.getMessage());
            return Result.error("获取论文详情失败");
        }
    }

    /**
     * 添加论文
     *
     * @param paper 论文对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addPaper(@RequestBody Paper paper) {
        try {
            boolean success = paperService.addPaper(paper);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加论文失败: {}", e.getMessage());
            return Result.error("添加论文失败");
        }
    }

    /**
     * 更新论文
     *
     * @param id    论文ID
     * @param paper 论文对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updatePaper(@PathVariable Integer id, @RequestBody Paper paper) {
        try {
            paper.setId(id);
            boolean success = paperService.updatePaper(paper);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新论文失败: {}", e.getMessage());
            return Result.error("更新论文失败");
        }
    }

    /**
     * 删除论文
     *
     * @param id 论文ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deletePaper(@PathVariable Integer id) {
        try {
            boolean success = paperService.deletePaper(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除论文失败: {}", e.getMessage());
            return Result.error("删除论文失败");
        }
    }
}
