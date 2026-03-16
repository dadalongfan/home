package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.academic.entity.News;
import com.academic.mapper.NewsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 新闻服务层
 *
 * @author Academic Team
 */
@Service
public class NewsService {

    @Autowired
    private NewsMapper newsMapper;

    /**
     * 分页查询新闻
     *
     * @param page     页码
     * @param pageSize 每页大小
     * @param category 分类（可选）
     * @param year     年份（可选）
     * @return 分页结果
     */
    public IPage<News> getNewsPage(int page, int pageSize, String category, Integer year) {
        Page<News> pageParam = new Page<>(page, pageSize);
        LambdaQueryWrapper<News> wrapper = new LambdaQueryWrapper<>();

        // 只查询上架的新闻
        wrapper.eq(News::getStatus, 1);

        // 分类筛选
        if (StringUtils.hasText(category)) {
            wrapper.eq(News::getCategory, category);
        }

        // 年份筛选
        if (year != null) {
            wrapper.apply("YEAR(publish_date) = {0}", year);
        }

        // 按发布日期降序排序
        wrapper.orderByDesc(News::getPublishDate);

        return newsMapper.selectPage(pageParam, wrapper);
    }

    /**
     * 获取所有新闻（不分页，用于管理后台）
     *
     * @return 新闻列表
     */
    public List<News> getAllNews() {
        return newsMapper.selectList(null);
    }

    /**
     * 根据ID获取新闻
     *
     * @param id 新闻ID
     * @return 新闻对象
     */
    public News getNewsById(Integer id) {
        return newsMapper.selectById(id);
    }

    /**
     * 添加新闻
     *
     * @param news 新闻对象
     * @return 是否成功
     */
    public boolean addNews(News news) {
        return newsMapper.insert(news) > 0;
    }

    /**
     * 更新新闻
     *
     * @param news 新闻对象
     * @return 是否成功
     */
    public boolean updateNews(News news) {
        return newsMapper.updateById(news) > 0;
    }

    /**
     * 删除新闻
     *
     * @param id 新闻ID
     * @return 是否成功
     */
    public boolean deleteNews(Integer id) {
        return newsMapper.deleteById(id) > 0;
    }

    /**
     * 获取重要新闻
     *
     * @return 重要新闻列表
     */
    public List<News> getImportantNews() {
        LambdaQueryWrapper<News> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(News::getIsImportant, true);
        wrapper.eq(News::getStatus, 1);
        wrapper.orderByDesc(News::getPublishDate);
        wrapper.last("LIMIT 5");
        return newsMapper.selectList(wrapper);
    }

    /**
     * 获取新闻年份列表
     *
     * @return 年份列表
     */
    public List<Integer> getNewsYears() {
        return newsMapper.selectList(
                new LambdaQueryWrapper<News>()
                        .select(News::getPublishDate)
                        .eq(News::getStatus, 1)
                        .groupBy(News::getPublishDate)
        ).stream()
                .map(news -> news.getPublishDate() != null ? news.getPublishDate().getYear() : null)
                .filter(year -> year != null)
                .distinct()
                .sorted((a, b) -> b.compareTo(a))
                .toList();
    }
}
