package com.kyl.vo;

import lombok.Data;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;

/**
 * @author WanJl
 * @version 1.0
 * @title UserAuth
 * @description
 * @create 2026/1/23
 */
@Data
public class UserAuth implements UserDetails {
    //id
    private String id;
    //用户名
    private String username;
    //密码
    private String password;
    //权限内置
    private Collection<SimpleGrantedAuthority> authorities;
    //用户类型
    private String userType;
    //昵称
    private String nickName;
    //用户职位
    private String post;

    //用户部门
    private String dept;

    //用户邮箱
    private String email;

    //真实姓名
    private String realName;
    //手机号
    private String mobile;
    //性别 0男 1女 2未知
    private String sex;

    /**
     * 创建者
     */
    private Long createBy;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新者
     */
    private Long updateBy;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 备注
     */
    private String remark;

    /**
     * 部门编号【当前】
     */
    private String deptNo;

    /**
     * 职位编号【当前】
     */
    private String postNo;

    /*
        有参构造方法
     */
    public UserAuth(UserVo userVo){
        this.setId(userVo.getId().toString());
        this.setUsername(userVo.getUsername());
        this.setPassword(userVo.getPassword());
        this.setUserType(userVo.getUserType());
        this.setNickName(userVo.getNickName());
        this.setPost(userVo.getPost());
        this.setDept(userVo.getDept());
        this.setEmail(userVo.getEmail());
        this.setRealName(userVo.getRealName());
        this.setMobile(userVo.getMobile());
        this.setSex(userVo.getSex());

        if (userVo.getResourceRequestPaths() !=null){
            authorities=new ArrayList<>();
            //遍历userVo的权限列表，拆开后一个一个加入到当前对象的权限列表中--lambda表达式-stream流的方式实现
            userVo.getResourceRequestPaths().forEach(resourceRequestPath -> {
                authorities.add(new SimpleGrantedAuthority(resourceRequestPath));
            });
            //普通方式实现
            /*
            Set<String> requestPaths = userVo.getResourceRequestPaths();
            for (String requestPath : requestPaths){
                authorities.add(new SimpleGrantedAuthority(requestPath));
            }
            */
        }


        this.setCreateBy(userVo.getCreateBy());
        this.setCreateTime(userVo.getCreateTime());
        this.setUpdateBy(userVo.getUpdateBy());
        this.setUpdateTime(userVo.getUpdateTime());
        this.setRemark(userVo.getRemark());
        this.setDeptNo(userVo.getDeptNo());
        this.setPostNo(userVo.getPostNo());

    }



    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
