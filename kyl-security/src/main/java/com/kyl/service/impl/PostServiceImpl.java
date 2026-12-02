package com.kyl.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.kyl.base.PageResponse;
import com.kyl.constant.SuperConstant;
import com.kyl.dto.PostDto;
import com.kyl.entity.Dept;
import com.kyl.entity.Post;
import com.kyl.mapper.PostMapper;
import com.kyl.service.DeptService;
import com.kyl.service.PostService;
import com.kyl.utils.BeanConv;
import com.kyl.utils.EmptyUtil;
import com.kyl.utils.NoProcessing;
import com.kyl.utils.UserThreadLocal;
import com.kyl.vo.DeptVo;
import com.kyl.vo.PostVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

/**
 * @author WanJl
 * @version 1.0
 * @title PostServiceImpl
 * @description
 * @create 2026/1/29
 */
@Service
@Slf4j
public class PostServiceImpl extends ServiceImpl<PostMapper, Post> implements PostService {
    @Resource
    private PostMapper postMapper;
    @Resource
    private DeptService deptService;
    /**
     * 查询岗位列表
     *
     * @param postDto  查询参数
     * @param pageNum  页码
     * @param pageSize 页尺寸
     * @return 岗位列表
     */
    @Override
    public PageResponse<PostVo> findPostPage(PostDto postDto, Integer pageNum, Integer pageSize) {
        //1、启动PageHelper分页插件
        PageHelper.startPage(pageNum, pageSize);
        //2、判空
        if (EmptyUtil.isNullOrEmpty(postDto.getDeptNo())){
            throw new RuntimeException("部门不能为空");
        }
        //3、调用mapper查询
        //判断，如果部门编号是疗养院编号，那么查询所有
        Page<List<PostVo>> page = null;
        if (postDto.getDeptNo().equals(SuperConstant.ROOT_PARENT_ID)){
            postDto.setDeptNo(null);
            page = postMapper.selectPage(postDto);
        }else {
            page = postMapper.selectPage(postDto);
        }
        //4、将查询结果转化为PageResponse
        PageResponse<PostVo> pageResponse = PageResponse.of(page, PostVo.class);
        log.info("查询岗位列表成功----->{}",pageResponse);
        //5、判断分页中是否有数据，如果不为空
        if (!EmptyUtil.isNullOrEmpty(pageResponse.getRecords())){
            //6、遍历分页数据--赋值部门名称
            for (PostVo postVo : pageResponse.getRecords()) {
                QueryWrapper<Dept> queryWrapper = new QueryWrapper<>();
                queryWrapper.eq("dept_no",postVo.getDeptNo());
                Dept dept = deptService.getOne(queryWrapper);
                DeptVo deptVo = BeanConv.toBean(dept, DeptVo.class);
                postVo.setDeptVo(deptVo);
            }
        }
        log.info("查询岗位列表成功----->{}",pageResponse.getRecords());
        return pageResponse;
    }

    /**
     * 保存岗位
     *
     * @param postDto
     * @return
     */
    @Override
    public Boolean savePost(PostDto postDto) {
        //1、转换PostVo为 Post
        Post post = BeanConv.toBean(postDto, Post.class);
        post.setUpdateBy(UserThreadLocal.getMgtUserId());
        //2、生成岗位编号
        String postNo = createPostNo(post.getDeptNo());
        post.setPostNo(postNo);
        //3、保存岗位
        boolean flag = this.save(post);
        return flag;
    }

    /**
     * 生成岗位编号
     * @param deptNo
     * @return
     */
    private String createPostNo(String deptNo) {
        //1、根据部门编号查询职位列表
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("dept_no",deptNo);
        List<Post> postList = this.list(queryWrapper);
        //2、判断当前部门下是否有职位
        if (EmptyUtil.isNullOrEmpty(postList)){ //没有职位
            return NoProcessing.createNo(deptNo,false);
        }else { //有职位
            Long postNo = postList.stream()
                    .map(post -> Long.valueOf(post.getPostNo()))
                    .max(Comparator.comparing(i -> i)).get();
            //生成岗位编号并返回给调用者
            return NoProcessing.createNo(String.valueOf(postNo),true);
        }

    }

    /**
     * 修改岗位
     *
     * @param postDto
     * @return
     */
    @Override
    public Boolean updatePost(PostDto postDto) {
        Post post = BeanConv.toBean(postDto, Post.class);
        //修改时间&修改人
        post.setUpdateTime(LocalDateTime.now());
        post.setUpdateBy(UserThreadLocal.getMgtUserId());
        boolean flag = this.updateById(post);
        return flag;
    }

    /**
     * 根据条件查询岗位列表
     *
     * @param postDto
     * @return
     */
    @Override
    public List<PostVo> findPostList(PostDto postDto) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("dept_no",postDto.getDeptNo());
        List<Post> postList = this.list(queryWrapper);
        List<PostVo> postVoList = BeanConv.toBeanList(postList, PostVo.class);
        return postVoList;
    }
}
