package com.gec.ai_agent_ctf.mapper;

import com.gec.ai_agent_ctf.entity.Challenge;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ChallengeMapper {

    List<Challenge> selectAll();

    Challenge selectById(@Param("id") Long id);

    int insert(Challenge challenge);

    int update(Challenge challenge);

    int deleteById(@Param("id") Long id);
}
