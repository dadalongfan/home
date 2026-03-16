package com.academic.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.academic.common.Result;
import com.academic.entity.News;
import com.academic.service.NewsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 新闻控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/news")
public class NewsController {

    @Autowired
    private NewsService newsService;

    /**
     * 分页查询新闻（前台展示用）
     *
     * @param page     页码（默认1）
     * @param pageSize 每页大小（默认10）
     * @param category 分类（可选）
     * @param year     年份（可选）
     * @return 新闻分页列表
     */
    @GetMapping("/page")
    public Result<IPage<News>> getNewsPage(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer year) {
        try {
            IPage<News> newsPage = newsService.getNewsPage(page, pageSize, category, year);
            return Result.success(newsPage);
        } catch (Exception e) {
            log.error("获取新闻列表失败: {}", e.getMessage());
            return Result.error("获取新闻列表失败");
        }
    }

    /**
     * 获取所有新闻（管理后台用）
     *
     * @return 新闻列表
     */
    @GetMapping("/list")
    public Result<List<News>> getAllNews() {
        try {
            List<News> newsList = newsService.getAllNews();
            return Result.success(newsList);
        } catch (Exception e) {
            log.error("获取所有新闻失败: {}", e.getMessage());
            return Result.error("获取所有新闻失败");
        }
    }

    /**
     * 根据ID获取新闻
     *
     * @param id 新闻ID
     * @return 新闻详情
     */
    @GetMapping("/{id}")
    public Result<News> getNewsById(@PathVariable Integer id) {
        try {
            News news = newsService.getNewsById(id);
            if (news == null) {
                return Result.error("新闻不存在");
            }
            return Result.success(news);
        } catch (Exception e) {
            log.error("获取新闻详情失败: {}", e.getMessage());
            return Result.error("获取新闻详情失败");
        }
    }

    /**
     * 添加新闻
     *
     * @param news 新闻对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addNews(@RequestBody News news) {
        try {
            boolean success = newsService.addNews(news);
            return success ? Result.success("添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            log.error("添加新闻失败: {}", e.getMessage());
            return Result.error("添加新闻失败");
        }
    }

    /**
     * 更新新闻
     *
     * @param id   新闻ID
     * @param news 新闻对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateNews(@PathVariable Integer id, @RequestBody News news) {
        try {
            news.setId(id);
            boolean success = newsService.updateNews(news);
            return success ? Result.success("更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            log.error("更新新闻失败: {}", e.getMessage());
            return Result.error("更新新闻失败");
        }
    }

    /**
     * 删除新闻
     *
     * @param id 新闻ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteNews(@PathVariable Integer id) {
        try {
            boolean success = newsService.deleteNews(id);
            return success ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            log.error("删除新闻失败: {}", e.getMessage());
            return Result.error("删除新闻失败");
        }
    }

    /**
     * 获取重要新闻
     *
     * @return 重要新闻列表
     */
    @GetMapping("/important")
    public Result<List<News>> getImportantNews() {
        try {
            List<News> newsList = newsService.getImportantNews();
            return Result.success(newsList);
        } catch (Exception e) {
            log.error("获取重要新闻失败: {}", e.getMessage());
            return Result.error("获取重要新闻失败");
        }
    }

    /**
     * 获取新闻年份列表
     *
     * @return 年份列表
     */
    @GetMapping("/years")
    public Result<List<Integer>> getNewsYears() {
        try {
            List<Integer> years = newsService.getNewsYears();
            return Result.success(years);
        } catch (Exception e) {
            log.error("获取新闻年份失败: {}", e.getMessage());
            return Result.error("获取新闻年份失败");
        }
    }
}
