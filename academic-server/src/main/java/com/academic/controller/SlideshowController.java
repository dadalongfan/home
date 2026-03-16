package com.academic.controller;

import com.academic.common.Result;
import com.academic.entity.Slideshow;
import com.academic.service.SlideshowService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 幻灯片控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/slideshow")
public class SlideshowController {

    @Autowired
    private SlideshowService slideshowService;

    /**
     * 获取所有启用的幻灯片
     *
     * @return 幻灯片列表
     */
    @GetMapping("/list")
    public Result<List<Slideshow>> getAllSlideshows() {
        try {
            List<Slideshow> slideshows = slideshowService.getAllSlideshows();
            return Result.success(slideshows);
        } catch (Exception e) {
            log.error("获取幻灯片列表失败: {}", e.getMessage());
            return Result.error("获取幻灯片列表失败");
        }
    }

    /**
     * 获取所有幻灯片（包括禁用的）
     *
     * @return 幻灯片列表
     */
    @GetMapping("/list/all")
    public Result<List<Slideshow>> getAllSlideshowsWithDisabled() {
        try {
            List<Slideshow> slideshows = slideshowService.getAllSlideshowsWithDisabled();
            return Result.success(slideshows);
        } catch (Exception e) {
            log.error("获取幻灯片列表失败: {}", e.getMessage());
            return Result.error("获取幻灯片列表失败");
        }
    }

    /**
     * 根据ID获取幻灯片
     *
     * @param id 幻灯片ID
     * @return 幻灯片详情
     */
    @GetMapping("/{id}")
    public Result<Slideshow> getSlideshowById(@PathVariable Integer id) {
        try {
            Slideshow slideshow = slideshowService.getSlideshowById(id);
            if (slideshow == null) {
                return Result.error("幻灯片不存在");
            }
            return Result.success(slideshow);
        } catch (Exception e) {
            log.error("获取幻灯片详情失败: {}", e.getMessage());
            return Result.error("获取幻灯片详情失败");
        }
    }

    /**
     * 添加幻灯片
     *
     * @param slideshow 幻灯片对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addSlideshow(@RequestBody Slideshow slideshow) {
        try {
            boolean success = slideshowService.addSlideshow(slideshow);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加幻灯片失败: {}", e.getMessage());
            return Result.error("添加幻灯片失败");
        }
    }

    /**
     * 更新幻灯片
     *
     * @param id        幻灯片ID
     * @param slideshow 幻灯片对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateSlideshow(@PathVariable Integer id, @RequestBody Slideshow slideshow) {
        try {
            slideshow.setId(id);
            boolean success = slideshowService.updateSlideshow(slideshow);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新幻灯片失败: {}", e.getMessage());
            return Result.error("更新幻灯片失败");
        }
    }

    /**
     * 删除幻灯片
     *
     * @param id 幻灯片ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteSlideshow(@PathVariable Integer id) {
        try {
            boolean success = slideshowService.deleteSlideshow(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除幻灯片失败: {}", e.getMessage());
            return Result.error("删除幻灯片失败");
        }
    }
}