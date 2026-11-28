package com.gec.ai_agent_ctf.generated.mapper;

import com.gec.ai_agent_ctf.generated.entity.SystemConfig;
import com.gec.ai_agent_ctf.generated.entity.SystemConfigExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SystemConfigMapper {
    long countByExample(SystemConfigExample example);

    int deleteByExample(SystemConfigExample example);

    int deleteByPrimaryKey(Long id);

    int insert(SystemConfig row);

    int insertSelective(SystemConfig row);

    List<SystemConfig> selectByExample(SystemConfigExample example);

    SystemConfig selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("row") SystemConfig row, @Param("example") SystemConfigExample example);

    int updateByExample(@Param("row") SystemConfig row, @Param("example") SystemConfigExample example);

    int updateByPrimaryKeySelective(SystemConfig row);

    int updateByPrimaryKey(SystemConfig row);
}