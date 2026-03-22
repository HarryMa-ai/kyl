package com.kyl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kyl.base.PageResponse;
import com.kyl.dto.PostDto;
import com.kyl.entity.Post;
import com.kyl.vo.PostVo;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title PostService
 * @description
 * @create 2026/1/29
 */
public interface PostService extends IService<Post> {
    /**
     * 查询岗位列表
     *
     * @param postDto 查询参数
     * @param pageNum 页码
     * @param pageSize 页尺寸
     * @return 岗位列表
     */
    PageResponse<PostVo> findPostPage(PostDto postDto, Integer pageNum, Integer pageSize);

    /**
     * 保存岗位
     * @param postDto
     * @return
     */
    Boolean savePost(PostDto postDto);
    /**
     * 修改岗位
     * @param postDto
     * @return
     */
    Boolean updatePost(PostDto postDto);

    /**
     * 根据条件查询岗位列表
     * @param postDto
     * @return
     */
    List<PostVo> findPostList(PostDto postDto);
}
