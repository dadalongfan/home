package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.Slideshow;
import com.academic.mapper.SlideshowMapper;
import com.academic.utils.FileDeleteUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 幻灯片服务层
 *
 * @author Academic Team
 */
@Service
public class SlideshowService {

    @Autowired
    private SlideshowMapper slideshowMapper;
    
    @Autowired
    private FileDeleteUtil fileDeleteUtil;

    /**
     * 获取所有启用的幻灯片
     *
     * @return 幻灯片列表
     */
    public List<Slideshow> getAllSlideshows() {
        LambdaQueryWrapper<Slideshow> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Slideshow::getStatus, 1);
        wrapper.orderByAsc(Slideshow::getSortOrder);
        wrapper.orderByDesc(Slideshow::getUpdatedAt);
        return slideshowMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取幻灯片
     *
     * @param id 幻灯片ID
     * @return 幻灯片对象
     */
    public Slideshow getSlideshowById(Integer id) {
        return slideshowMapper.selectById(id);
    }

    /**
     * 添加幻灯片
     *
     * @param slideshow 幻灯片对象
     * @return 是否成功
     */
    public boolean addSlideshow(Slideshow slideshow) {
        return slideshowMapper.insert(slideshow) > 0;
    }

    /**
     * 更新幻灯片
     *
     * @param slideshow 幻灯片对象
     * @return 是否成功
     */
    public boolean updateSlideshow(Slideshow slideshow) {
        // 先获取旧的幻灯片记录，用于删除旧图片
        Slideshow oldSlideshow = slideshowMapper.selectById(slideshow.getId());
        if (oldSlideshow != null && oldSlideshow.getImageUrl() != null) {
            // 如果图片URL发生了变化，删除旧图片
            if (!oldSlideshow.getImageUrl().equals(slideshow.getImageUrl())) {
                fileDeleteUtil.deleteFileByUrl(oldSlideshow.getImageUrl());
            }
        }
        return slideshowMapper.updateById(slideshow) > 0;
    }

    /**
     * 删除幻灯片
     *
     * @param id 幻灯片ID
     * @return 是否成功
     */
    public boolean deleteSlideshow(Integer id) {
        // 先获取幻灯片记录，用于删除图片
        Slideshow slideshow = slideshowMapper.selectById(id);
        if (slideshow != null && slideshow.getImageUrl() != null) {
            // 删除本地文件
            fileDeleteUtil.deleteFileByUrl(slideshow.getImageUrl());
        }
        return slideshowMapper.deleteById(id) > 0;
    }

    /**
     * 获取所有幻灯片（包括禁用的）
     *
     * @return 幻灯片列表
     */
    public List<Slideshow> getAllSlideshowsWithDisabled() {
        LambdaQueryWrapper<Slideshow> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Slideshow::getSortOrder);
        wrapper.orderByDesc(Slideshow::getUpdatedAt);
        return slideshowMapper.selectList(wrapper);
    }
}