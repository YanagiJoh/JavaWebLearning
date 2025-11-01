package com.schedule.test;

import com.schedule.dao.BaseDao;
import com.schedule.pojo.SysUser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TestBaseDao {

    private static BaseDao baseDao;

    @BeforeAll
    public static void initBasedao() {
        baseDao = new BaseDao();
    }

    @Test
    public void testBaseQueryObject() {

        String sql = "select count(1) from sys_user";
        Long count = baseDao.baseQueryObject(Long.class, sql);
        System.out.println(count);

    }

    @Test
    public void testBaseQuery() {

        String sql = "select ′uid′ uid,′username′ username,′user_pwd′ userPwd from sys_user";
        List<SysUser> sysUsers = baseDao.baseQuery(SysUser.class, sql);
        sysUsers.forEach(System.out::println);

    }

    @Test
    public void testBaseUpdate() {

        String sql = "insert into sys_schedule values (DEFAULT,?,?,?)";
        int rows = baseDao.baseUpdate(sql,1,"学习JAVA",0);
        System.out.println(rows);

    }
}
