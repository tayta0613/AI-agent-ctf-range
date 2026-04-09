package com.gec.ai_agent_ctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gec.ai_agent_ctf.entity.Challenge;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ChallengeMapper extends BaseMapper<Challenge> {
}
