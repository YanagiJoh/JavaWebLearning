package com.schedule.dao;

import com.schedule.pojo.SysUser;

public interface SysUserDao {

    int addSysUser(SysUser sysUser);

    SysUser findByUsername(String username);
}
