package com.gec.ai_agent_ctf.mapper;

import com.gec.ai_agent_ctf.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.Date;
import java.util.List;

@Mapper
public interface UserMapper {

    List<User> selectAll();

    User selectById(@Param("id") Long id);

    User selectByUsername(@Param("username") String username);

    int insert(User user);

    int update(User user);

    int deleteById(@Param("id") Long id);

    int updateLoginInfo(@Param("id") Long id, @Param("loginIp") String loginIp, @Param("loginDate") Date loginDate);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
