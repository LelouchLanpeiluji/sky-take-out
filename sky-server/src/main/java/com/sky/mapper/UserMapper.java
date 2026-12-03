package com.sky.mapper;

import com.sky.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;

@Mapper
public interface UserMapper {

    /**
     * 根据openid查询用户
     * @param openid 微信用户唯一标识
     * @return 用户
     */
    @Select("select * from user where openid = #{openid}")
    User getByOpenid(String openid);

    /**
     * 插入数据
     * @param user 用户对象
     */
    void insert(User user);

    /**
     * 根据id查询用户
     * @param id 用户id
     * @return 用户
     */
    @Select("select * from user where id = #{id}")
    User getById(Long id);

    /**
     * 根据动态条件统计用户数量
     * @param begin 开始时间
     * @param end 结束时间
     * @return 用户数量
     */
    Integer countByMap(@Param("begin") LocalDateTime begin,
                       @Param("end") LocalDateTime end);

}
