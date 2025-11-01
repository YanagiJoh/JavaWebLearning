package com.schedule.service.impl;

import com.schedule.dao.SysUserDao;
import com.schedule.dao.impl.SysUserDaoImpl;
import com.schedule.pojo.SysUser;
import com.schedule.service.SysUserService;
import com.schedule.util.MD5Util;

public class SysUserServiceImpl implements SysUserService {

    private SysUserDao userDao = new SysUserDaoImpl();

    @Override
    public int regist(SysUser sysUser) {

        String userPwd = sysUser.getUserPwd();
        String encrypt = MD5Util.encrypt(userPwd);
        sysUser.setUserPwd(encrypt);
        return userDao.addSysUser(sysUser);

    }

    @Override
    public SysUser findByUsername(String username) {

        return userDao.findByUsername(username);

    }
}
