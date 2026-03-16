package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.Recruitment;
import com.academic.mapper.RecruitmentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 招聘信息服务层
 *
 * @author Academic Team
 */
@Service
public class RecruitmentService {

    @Autowired
    private RecruitmentMapper recruitmentMapper;

    /**
     * 获取所有招聘信息
     *
     * @return 招聘信息列表
     */
    public List<Recruitment> getAllRecruitments() {
        LambdaQueryWrapper<Recruitment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Recruitment::getStatus, 1);
        wrapper.orderByAsc(Recruitment::getSortOrder);
        wrapper.orderByDesc(Recruitment::getUpdatedAt);
        return recruitmentMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取招聘信息
     *
     * @param id 招聘信息ID
     * @return 招聘信息对象
     */
    public Recruitment getRecruitmentById(Integer id) {
        return recruitmentMapper.selectById(id);
    }

    /**
     * 添加招聘信息
     *
     * @param recruitment 招聘信息对象
     * @return 是否成功
     */
    public boolean addRecruitment(Recruitment recruitment) {
        return recruitmentMapper.insert(recruitment) > 0;
    }

    /**
     * 更新招聘信息
     *
     * @param recruitment 招聘信息对象
     * @return 是否成功
     */
    public boolean updateRecruitment(Recruitment recruitment) {
        return recruitmentMapper.updateById(recruitment) > 0;
    }

    /**
     * 删除招聘信息
     *
     * @param id 招聘信息ID
     * @return 是否成功
     */
    public boolean deleteRecruitment(Integer id) {
        return recruitmentMapper.deleteById(id) > 0;
    }

    /**
     * 根据类别获取招聘信息
     *
     * @param category 招聘信息类别
     * @return 招聘信息列表
     */
    public List<Recruitment> getRecruitmentsByCategory(String category) {
        LambdaQueryWrapper<Recruitment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Recruitment::getCategory, category);
        wrapper.eq(Recruitment::getStatus, 1);
        wrapper.orderByAsc(Recruitment::getSortOrder);
        return recruitmentMapper.selectList(wrapper);
    }

    /**
     * 获取所有招聘信息（包括禁用的）
     *
     * @return 招聘信息列表
     */
    public List<Recruitment> getAllRecruitmentsWithDisabled() {
        LambdaQueryWrapper<Recruitment> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Recruitment::getSortOrder);
        wrapper.orderByDesc(Recruitment::getUpdatedAt);
        return recruitmentMapper.selectList(wrapper);
    }
}