package com.kyl.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.github.pagehelper.Page;
import com.kyl.dto.PostDto;
import com.kyl.entity.Post;
import com.kyl.vo.PostVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title PostMapper
 * @description
 * @create 2026/1/29
 */
@Mapper
public interface PostMapper extends BaseMapper<Post> {

    /**
     * 根据条件查询岗位列表
     * @param postDto
     * @return
     */
    Page<List<PostVo>> selectPage(@Param("postDto") PostDto postDto);
}
