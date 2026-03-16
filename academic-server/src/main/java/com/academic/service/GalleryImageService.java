package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.GalleryImage;
import com.academic.mapper.GalleryImageMapper;
import com.academic.utils.FileDeleteUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 相册图片服务层
 *
 * @author Academic Team
 */
@Service
public class GalleryImageService {

    @Autowired
    private GalleryImageMapper galleryImageMapper;
    
    @Autowired
    private FileDeleteUtil fileDeleteUtil;

    /**
     * 获取所有启用的图片
     *
     * @return 图片列表
     */
    public List<GalleryImage> getAllImages() {
        LambdaQueryWrapper<GalleryImage> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(GalleryImage::getStatus, 1);
        wrapper.orderByDesc(GalleryImage::getUploadDate);
        return galleryImageMapper.selectList(wrapper);
    }

    /**
     * 根据分类ID获取图片
     *
     * @param categoryId 分类ID
     * @return 图片列表
     */
    public List<GalleryImage> getImagesByCategoryId(Integer categoryId) {
        LambdaQueryWrapper<GalleryImage> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(GalleryImage::getCategoryId, categoryId);
        wrapper.eq(GalleryImage::getStatus, 1);
        wrapper.orderByDesc(GalleryImage::getUploadDate);
        return galleryImageMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取图片
     *
     * @param id 图片ID
     * @return 图片对象
     */
    public GalleryImage getImageById(Integer id) {
        return galleryImageMapper.selectById(id);
    }

    /**
     * 添加图片
     *
     * @param image 图片对象
     * @return 是否成功
     */
    public boolean addImage(GalleryImage image) {
        return galleryImageMapper.insert(image) > 0;
    }

    /**
     * 更新图片
     *
     * @param image 图片对象
     * @return 是否成功
     */
    public boolean updateImage(GalleryImage image) {
        // 先获取旧的图片记录，用于删除旧图片
        GalleryImage oldImage = galleryImageMapper.selectById(image.getId());
        if (oldImage != null && oldImage.getImageUrl() != null) {
            // 如果图片URL发生了变化，删除旧图片
            if (!oldImage.getImageUrl().equals(image.getImageUrl())) {
                fileDeleteUtil.deleteFileByUrl(oldImage.getImageUrl());
            }
        }
        return galleryImageMapper.updateById(image) > 0;
    }

    /**
     * 删除图片
     *
     * @param id 图片ID
     * @return 是否成功
     */
    public boolean deleteImage(Integer id) {
        // 先获取图片记录，用于删除图片
        GalleryImage image = galleryImageMapper.selectById(id);
        if (image != null && image.getImageUrl() != null) {
            // 删除本地图片文件
            fileDeleteUtil.deleteFileByUrl(image.getImageUrl());
        }
        return galleryImageMapper.deleteById(id) > 0;
    }

    /**
     * 获取所有图片（包括禁用的）
     *
     * @return 图片列表
     */
    public List<GalleryImage> getAllImagesWithDisabled() {
        LambdaQueryWrapper<GalleryImage> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(GalleryImage::getUploadDate);
        return galleryImageMapper.selectList(wrapper);
    }
}
