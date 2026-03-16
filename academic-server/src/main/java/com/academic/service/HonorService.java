package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.Honor;
import com.academic.mapper.HonorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 荣誉服务层
 *
 * @author Academic Team
 */
@Service
public class HonorService {

    @Autowired
    private HonorMapper honorMapper;

    /**
     * 获取所有荣誉
     *
     * @return 荣誉列表
     */
    public List<Honor> getAllHonors() {
        LambdaQueryWrapper<Honor> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Honor::getStatus, 1);
        wrapper.orderByDesc(Honor::getAwardDate);
        return honorMapper.selectList(wrapper);
    }

    /**
     * 获取所有荣誉（包括禁用的）
     *
     * @return 荣誉列表
     */
    public List<Honor> getAllHonorsWithDisabled() {
        LambdaQueryWrapper<Honor> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Honor::getAwardDate);
        return honorMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取荣誉
     *
     * @param id 荣誉ID
     * @return 荣誉对象
     */
    public Honor getHonorById(Integer id) {
        return honorMapper.selectById(id);
    }

    /**
     * 添加荣誉
     *
     * @param honor 荣誉对象
     * @return 是否成功
     */
    public boolean addHonor(Honor honor) {
        return honorMapper.insert(honor) > 0;
    }

    /**
     * 更新荣誉
     *
     * @param honor 荣誉对象
     * @return 是否成功
     */
    public boolean updateHonor(Honor honor) {
        return honorMapper.updateById(honor) > 0;
    }

    /**
     * 删除荣誉
     *
     * @param id 荣誉ID
     * @return 是否成功
     */
    public boolean deleteHonor(Integer id) {
        return honorMapper.deleteById(id) > 0;
    }
}
