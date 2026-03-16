package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.GalleryCategory;
import com.academic.service.GalleryCategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 相册分类控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/gallery-categories")
public class GalleryCategoryController {

    @Autowired
    private GalleryCategoryService galleryCategoryService;

    /**
     * 获取所有启用的分类
     *
     * @return 分类列表
     */
    @GetMapping("/list")
    public Result<List<GalleryCategory>> getAllCategories() {
        try {
            List<GalleryCategory> categories = galleryCategoryService.getAllCategories();
            return Result.success(categories);
        } catch (Exception e) {
            log.error("获取分类列表失败: {}", e.getMessage());
            return Result.error("获取分类列表失败");
        }
    }

    /**
     * 获取所有分类（包括禁用的）
     *
     * @return 分类列表
     */
    @GetMapping("/list/all")
    public Result<List<GalleryCategory>> getAllCategoriesWithDisabled() {
        try {
            List<GalleryCategory> categories = galleryCategoryService.getAllCategoriesWithDisabled();
            return Result.success(categories);
        } catch (Exception e) {
            log.error("获取分类列表失败: {}", e.getMessage());
            return Result.error("获取分类列表失败");
        }
    }

    /**
     * 根据ID获取分类
     *
     * @param id 分类ID
     * @return 分类详情
     */
    @GetMapping("/{id}")
    public Result<GalleryCategory> getCategoryById(@PathVariable Integer id) {
        try {
            GalleryCategory category = galleryCategoryService.getCategoryById(id);
            if (category == null) {
                return Result.error("分类不存在");
            }
            return Result.success(category);
        } catch (Exception e) {
            log.error("获取分类详情失败: {}", e.getMessage());
            return Result.error("获取分类详情失败");
        }
    }

    /**
     * 添加分类
     *
     * @param category 分类对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addCategory(@RequestBody GalleryCategory category) {
        try {
            boolean success = galleryCategoryService.addCategory(category);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加分类失败: {}", e.getMessage());
            return Result.error("添加分类失败");
        }
    }

    /**
     * 更新分类
     *
     * @param id       分类ID
     * @param category 分类对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateCategory(@PathVariable Integer id, @RequestBody GalleryCategory category) {
        try {
            category.setId(id);
            boolean success = galleryCategoryService.updateCategory(category);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新分类失败: {}", e.getMessage());
            return Result.error("更新分类失败");
        }
    }

    /**
     * 删除分类
     *
     * @param id 分类ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteCategory(@PathVariable Integer id) {
        try {
            boolean success = galleryCategoryService.deleteCategory(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除分类失败: {}", e.getMessage());
            return Result.error("删除分类失败");
        }
    }
}
