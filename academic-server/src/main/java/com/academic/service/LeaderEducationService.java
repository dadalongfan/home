package com.academic.service;

import com.academic.entity.LeaderEducation;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 负责人教育经历Service接口
 *
 * @author Academic Team
 */
public interface LeaderEducationService extends IService<LeaderEducation> {

    /**
     * 根据负责人ID获取教育经历列表
     *
     * @param leaderId 负责人ID
     * @return 教育经历列表
     */
    List<LeaderEducation> getByLeaderId(Integer leaderId);
}
