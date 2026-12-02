package com.kyl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kyl.entity.RoleDept;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RoleDeptMapper extends BaseMapper<RoleDept> {

    int deleteByRoleId(Long roleId);
}
