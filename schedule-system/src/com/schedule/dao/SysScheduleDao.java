package com.schedule.dao;

import com.schedule.pojo.SysSchedule;

import java.util.List;

public interface SysScheduleDao {

    /**
     * 用于向数据库中增加一条日程记录
     * @param schedule 日程数据以SysSchedule对象形式入参
     * @return 返回影响数据库记录的行数，行数为0说明增加失败，行数大于0说明增加成功
     */
    int addSchedule(SysSchedule schedule);

    /**
     * 查询所有用户的日程
     * @return 将所有日程放入一个List<SysSchedule>
     */
    List<SysSchedule> findAll();

    List<SysSchedule> findItemListByUid(int uid);

    Integer addDefault(int uid);

    Integer updateSchedule(SysSchedule schedule);

    Integer removeSchedule(int sid);
}
