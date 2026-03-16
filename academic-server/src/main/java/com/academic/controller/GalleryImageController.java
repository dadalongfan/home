package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.GalleryImage;
import com.academic.service.GalleryImageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 相册图片控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/gallery-images")
public class GalleryImageController {

    @Autowired
    private GalleryImageService galleryImageService;

    /**
     * 获取所有启用的图片
     *
     * @return 图片列表
     */
    @GetMapping("/list")
    public Result<List<GalleryImage>> getAllImages() {
        try {
            List<GalleryImage> images = galleryImageService.getAllImages();
            return Result.success(images);
        } catch (Exception e) {
            log.error("获取图片列表失败: {}", e.getMessage());
            return Result.error("获取图片列表失败");
        }
    }

    /**
     * 根据分类ID获取图片
     *
     * @param categoryId 分类ID
     * @return 图片列表
     */
    @GetMapping("/category/{categoryId}")
    public Result<List<GalleryImage>> getImagesByCategoryId(@PathVariable Integer categoryId) {
        try {
            List<GalleryImage> images = galleryImageService.getImagesByCategoryId(categoryId);
            return Result.success(images);
        } catch (Exception e) {
            log.error("获取图片列表失败: {}", e.getMessage());
            return Result.error("获取图片列表失败");
        }
    }

    /**
     * 获取所有图片（包括禁用的）
     *
     * @return 图片列表
     */
    @GetMapping("/list/all")
    public Result<List<GalleryImage>> getAllImagesWithDisabled() {
        try {
            List<GalleryImage> images = galleryImageService.getAllImagesWithDisabled();
            return Result.success(images);
        } catch (Exception e) {
            log.error("获取图片列表失败: {}", e.getMessage());
            return Result.error("获取图片列表失败");
        }
    }

    /**
     * 根据ID获取图片
     *
     * @param id 图片ID
     * @return 图片详情
     */
    @GetMapping("/{id}")
    public Result<GalleryImage> getImageById(@PathVariable Integer id) {
        try {
            GalleryImage image = galleryImageService.getImageById(id);
            if (image == null) {
                return Result.error("图片不存在");
            }
            return Result.success(image);
        } catch (Exception e) {
            log.error("获取图片详情失败: {}", e.getMessage());
            return Result.error("获取图片详情失败");
        }
    }

    /**
     * 添加图片
     *
     * @param image 图片对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addImage(@RequestBody GalleryImage image) {
        try {
            boolean success = galleryImageService.addImage(image);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加图片失败: {}", e.getMessage());
            return Result.error("添加图片失败");
        }
    }

    /**
     * 更新图片
     *
     * @param id    图片ID
     * @param image 图片对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateImage(@PathVariable Integer id, @RequestBody GalleryImage image) {
        try {
            image.setId(id);
            boolean success = galleryImageService.updateImage(image);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新图片失败: {}", e.getMessage());
            return Result.error("更新图片失败");
        }
    }

    /**
     * 删除图片
     *
     * @param id 图片ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteImage(@PathVariable Integer id) {
        try {
            boolean success = galleryImageService.deleteImage(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除图片失败: {}", e.getMessage());
            return Result.error("删除图片失败");
        }
    }
}
