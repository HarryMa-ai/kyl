package com.kyl.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kyl.base.PageResponse;
import com.kyl.base.ResponseResult;
import com.kyl.constant.SuperConstant;
import com.kyl.dto.PostDto;
import com.kyl.entity.Post;
import com.kyl.service.PostService;
import com.kyl.vo.PostVo;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title PostController
 * @description
 * @create 2026/1/29
 */
@RestController
@RequestMapping("/post")
public class PostController {
    @Resource
    private PostService postService;

    /**
     * 分页查询岗位列表
     * @param postDto 查询参数
     * @param pageNum 页码
     * @param pageSize 页尺寸
     * @return
     */
    @PostMapping("/page/{pageNum}/{pageSize}")
    public ResponseResult<PageResponse<PostVo>> page(@RequestBody PostDto postDto,
                               @PathVariable("pageNum") Integer pageNum,
                               @PathVariable("pageSize") Integer pageSize) {

        PageResponse<PostVo> pageResponse=postService.findPostPage(postDto, pageNum, pageSize);
        return ResponseResult.success(pageResponse);
    }

    /**
     * 保存岗位
     * @param postDto
     * @return
     */
    @PutMapping
    public ResponseResult<Boolean> savePost(@RequestBody PostDto postDto){
        return ResponseResult.success(postService.savePost(postDto));
    }

    /**
     * 修改岗位
     * @param postDto
     * @return
     */
    @PatchMapping
    public ResponseResult<Boolean> updatePost(@RequestBody PostDto postDto){
        return ResponseResult.success(postService.updatePost(postDto));
    }

    /**
     * 删除岗位
     * @param postNo
     * @return
     */
    @DeleteMapping("/{postNo}")
    public ResponseResult<Boolean> deletePost(@PathVariable("postNo") String postNo){
        QueryWrapper<Post> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("post_no", postNo);
        return ResponseResult.success(postService.remove(queryWrapper));
    }

    /**
     * 根据部门编号查询职位列表
     */
    @PostMapping("/list")
    public ResponseResult<List<PostVo>> findPostList(@RequestBody PostDto postDto){
        List<PostVo> postVoList = postService.findPostList(postDto);
        return ResponseResult.success(postVoList);
    }

}
