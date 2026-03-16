package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.GalleryCategory;
import com.academic.mapper.GalleryCategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 相册分类服务层
 *
 * @author Academic Team
 */
@Service
public class GalleryCategoryService {

    @Autowired
    private GalleryCategoryMapper galleryCategoryMapper;

    /**
     * 获取所有启用的分类
     *
     * @return 分类列表
     */
    public List<GalleryCategory> getAllCategories() {
        LambdaQueryWrapper<GalleryCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(GalleryCategory::getStatus, 1);
        wrapper.orderByAsc(GalleryCategory::getSortOrder);
        return galleryCategoryMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取分类
     *
     * @param id 分类ID
     * @return 分类对象
     */
    public GalleryCategory getCategoryById(Integer id) {
        return galleryCategoryMapper.selectById(id);
    }

    /**
     * 添加分类
     *
     * @param category 分类对象
     * @return 是否成功
     */
    public boolean addCategory(GalleryCategory category) {
        return galleryCategoryMapper.insert(category) > 0;
    }

    /**
     * 更新分类
     *
     * @param category 分类对象
     * @return 是否成功
     */
    public boolean updateCategory(GalleryCategory category) {
        return galleryCategoryMapper.updateById(category) > 0;
    }

    /**
     * 删除分类
     *
     * @param id 分类ID
     * @return 是否成功
     */
    public boolean deleteCategory(Integer id) {
        return galleryCategoryMapper.deleteById(id) > 0;
    }

    /**
     * 获取所有分类（包括禁用的）
     *
     * @return 分类列表
     */
    public List<GalleryCategory> getAllCategoriesWithDisabled() {
        LambdaQueryWrapper<GalleryCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(GalleryCategory::getSortOrder);
        return galleryCategoryMapper.selectList(wrapper);
    }
}
