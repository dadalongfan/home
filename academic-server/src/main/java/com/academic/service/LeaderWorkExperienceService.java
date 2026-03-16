package com.academic.service;

import com.academic.entity.LeaderWorkExperience;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 负责人工作经历Service接口
 *
 * @author Academic Team
 */
public interface LeaderWorkExperienceService extends IService<LeaderWorkExperience> {

    /**
     * 根据负责人ID获取工作经历列表
     *
     * @param leaderId 负责人ID
     * @return 工作经历列表
     */
    List<LeaderWorkExperience> getByLeaderId(Integer leaderId);
}
