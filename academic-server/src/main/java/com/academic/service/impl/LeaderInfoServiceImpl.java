package com.academic.service.impl;

import com.academic.entity.LeaderInfo;
import com.academic.mapper.LeaderInfoMapper;
import com.academic.service.LeaderInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 负责人信息Service实现类
 *
 * @author Academic Team
 */
@Service
public class LeaderInfoServiceImpl extends ServiceImpl<LeaderInfoMapper, LeaderInfo> implements LeaderInfoService {
}
