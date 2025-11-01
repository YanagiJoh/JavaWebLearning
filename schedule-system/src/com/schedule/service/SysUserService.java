package com.schedule.service;

import com.schedule.pojo.SysUser;

/**
 * 该接口定义了以sys_user表格为核心的业务处理功能
 */
public interface SysUserService {

    int regist(SysUser sysUser);

    SysUser findByUsername(String username);
}
