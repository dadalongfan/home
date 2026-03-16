package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.Patent;
import com.academic.mapper.PatentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 专利服务层
 *
 * @author Academic Team
 */
@Service
public class PatentService {

    @Autowired
    private PatentMapper patentMapper;

    /**
     * 获取所有专利
     *
     * @return 专利列表
     */
    public List<Patent> getAllPatents() {
        LambdaQueryWrapper<Patent> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Patent::getStatus, 1);
        wrapper.orderByDesc(Patent::getAuthorizationDate);
        return patentMapper.selectList(wrapper);
    }

    /**
     * 获取所有专利（包括禁用的）
     *
     * @return 专利列表
     */
    public List<Patent> getAllPatentsWithDisabled() {
        LambdaQueryWrapper<Patent> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Patent::getAuthorizationDate);
        return patentMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取专利
     *
     * @param id 专利ID
     * @return 专利对象
     */
    public Patent getPatentById(Integer id) {
        return patentMapper.selectById(id);
    }

    /**
     * 添加专利
     *
     * @param patent 专利对象
     * @return 是否成功
     */
    public boolean addPatent(Patent patent) {
        return patentMapper.insert(patent) > 0;
    }

    /**
     * 更新专利
     *
     * @param patent 专利对象
     * @return 是否成功
     */
    public boolean updatePatent(Patent patent) {
        return patentMapper.updateById(patent) > 0;
    }

    /**
     * 删除专利
     *
     * @param id 专利ID
     * @return 是否成功
     */
    public boolean deletePatent(Integer id) {
        return patentMapper.deleteById(id) > 0;
    }
}
