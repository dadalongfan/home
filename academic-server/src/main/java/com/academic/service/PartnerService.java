package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.Partner;
import com.academic.mapper.PartnerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 合作伙伴服务层
 *
 * @author Academic Team
 */
@Service
public class PartnerService {

    @Autowired
    private PartnerMapper partnerMapper;

    /**
     * 获取所有合作伙伴
     *
     * @return 合作伙伴列表
     */
    public List<Partner> getAllPartners() {
        LambdaQueryWrapper<Partner> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Partner::getStatus, 1);
        wrapper.orderByAsc(Partner::getId);
        return partnerMapper.selectList(wrapper);
    }

    /**
     * 获取所有合作伙伴（包括禁用的）
     *
     * @return 合作伙伴列表
     */
    public List<Partner> getAllPartnersWithDisabled() {
        LambdaQueryWrapper<Partner> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Partner::getId);
        return partnerMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取合作伙伴
     *
     * @param id 合作伙伴ID
     * @return 合作伙伴对象
     */
    public Partner getPartnerById(Integer id) {
        return partnerMapper.selectById(id);
    }

    /**
     * 添加合作伙伴
     *
     * @param partner 合作伙伴对象
     * @return 是否成功
     */
    public boolean addPartner(Partner partner) {
        return partnerMapper.insert(partner) > 0;
    }

    /**
     * 更新合作伙伴
     *
     * @param partner 合作伙伴对象
     * @return 是否成功
     */
    public boolean updatePartner(Partner partner) {
        return partnerMapper.updateById(partner) > 0;
    }

    /**
     * 删除合作伙伴
     *
     * @param id 合作伙伴ID
     * @return 是否成功
     */
    public boolean deletePartner(Integer id) {
        return partnerMapper.deleteById(id) > 0;
    }
}
