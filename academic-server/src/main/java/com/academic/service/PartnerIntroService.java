package com.academic.service;

import com.academic.entity.PartnerIntro;
import com.academic.mapper.PartnerIntroMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 合作介绍服务类
 */
@Service
public class PartnerIntroService extends ServiceImpl<PartnerIntroMapper, PartnerIntro> {

    /**
     * 获取显示的合作介绍
     */
    public PartnerIntro getVisibleOne() {
        return baseMapper.selectVisibleOne();
    }
}
