package com.schedule.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.schedule.common.Result;
import com.schedule.common.ResultCodeEnum;
import com.schedule.pojo.SysUser;
import com.schedule.service.SysUserService;
import com.schedule.service.impl.SysUserServiceImpl;
import com.schedule.util.MD5Util;
import com.schedule.util.WebUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/user/*")
public class SysUserController extends BaseController {

    private SysUserService userService = new SysUserServiceImpl();

    protected void checkUsernameUsed(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String username = req.getParameter("username");

        SysUser sysUser = userService.findByUsername(username);

        Result result = Result.ok(null);

        if (null != sysUser) {
            result = Result.build(null, ResultCodeEnum.USERNAME_USED);
        }

        WebUtil.writeJson(resp, result);

    }

    protected void login(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        SysUser sysUser = WebUtil.readJson(req, SysUser.class);

        SysUser loginUser = userService.findByUsername(sysUser.getUsername());

        Result result = null;

        if (null == loginUser) {
            result = Result.build(null, ResultCodeEnum.USERNAME_ERROR);
        } else if (!MD5Util.encrypt(sysUser.getUserPwd()).equals(loginUser.getUserPwd())) {
            result = Result.build(null, ResultCodeEnum.PASSWORD_ERROR);
        } else {
            Map data = new HashMap();
            loginUser.setUserPwd("");
            data.put("loginUser",loginUser);
            result = Result.ok(data);
        }

        WebUtil.writeJson(resp,result);

    }

    protected void regist(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        SysUser registUser = WebUtil.readJson(req, SysUser.class);

        int rows = userService.regist(registUser);

        Result result = Result.ok(null);

        if (rows < 1) {
            result = Result.build(null, ResultCodeEnum.USERNAME_USED);
        }

        WebUtil.writeJson(resp, result);
    }

}
