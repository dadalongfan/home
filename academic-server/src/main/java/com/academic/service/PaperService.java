package com.academic.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.academic.entity.Paper;
import com.academic.mapper.PaperMapper;
import com.academic.utils.FileDeleteUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 论文服务层
 *
 * @author Academic Team
 */
@Service
public class PaperService {

    @Autowired
    private PaperMapper paperMapper;
    
    @Autowired
    private FileDeleteUtil fileDeleteUtil;

    /**
     * 获取所有论文
     *
     * @return 论文列表
     */
    public List<Paper> getAllPapers() {
        LambdaQueryWrapper<Paper> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Paper::getStatus, 1);
        wrapper.orderByDesc(Paper::getYear);
        return paperMapper.selectList(wrapper);
    }

    /**
     * 获取所有论文（包括禁用的）
     *
     * @return 论文列表
     */
    public List<Paper> getAllPapersWithDisabled() {
        LambdaQueryWrapper<Paper> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Paper::getYear);
        return paperMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取论文
     *
     * @param id 论文ID
     * @return 论文对象
     */
    public Paper getPaperById(Integer id) {
        return paperMapper.selectById(id);
    }

    /**
     * 添加论文
     *
     * @param paper 论文对象
     * @return 是否成功
     */
    public boolean addPaper(Paper paper) {
        return paperMapper.insert(paper) > 0;
    }

    /**
     * 更新论文
     *
     * @param paper 论文对象
     * @return 是否成功
     */
    public boolean updatePaper(Paper paper) {
        // 先获取旧的论文记录，用于删除旧PDF文件
        Paper oldPaper = paperMapper.selectById(paper.getId());
        if (oldPaper != null && oldPaper.getPdfUrl() != null) {
            // 如果PDF URL发生了变化，删除旧PDF文件
            if (!oldPaper.getPdfUrl().equals(paper.getPdfUrl())) {
                fileDeleteUtil.deleteFileByUrl(oldPaper.getPdfUrl());
            }
        }
        return paperMapper.updateById(paper) > 0;
    }

    /**
     * 删除论文
     *
     * @param id 论文ID
     * @return 是否成功
     */
    public boolean deletePaper(Integer id) {
        // 先获取论文记录，用于删除PDF文件
        Paper paper = paperMapper.selectById(id);
        if (paper != null && paper.getPdfUrl() != null) {
            // 删除本地PDF文件
            fileDeleteUtil.deleteFileByUrl(paper.getPdfUrl());
        }
        return paperMapper.deleteById(id) > 0;
    }
}
