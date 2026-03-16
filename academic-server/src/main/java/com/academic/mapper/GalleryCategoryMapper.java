package com.academic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.academic.entity.GalleryCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 相册分类Mapper接口
 *
 * @author Academic Team
 */
@Mapper
public interface GalleryCategoryMapper extends BaseMapper<GalleryCategory> {
}
