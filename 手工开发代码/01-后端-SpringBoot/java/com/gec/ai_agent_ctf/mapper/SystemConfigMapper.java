package com.gec.ai_agent_ctf.mapper;

import com.gec.ai_agent_ctf.entity.SystemConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SystemConfigMapper {

    SystemConfig selectOne();

    int insert(SystemConfig config);

    int update(SystemConfig config);
}
