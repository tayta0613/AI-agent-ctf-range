package com.gec.ai_agent_ctf.mapper;

import com.gec.ai_agent_ctf.entity.LoginLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginLogMapper {

    int insert(LoginLog log);
}
