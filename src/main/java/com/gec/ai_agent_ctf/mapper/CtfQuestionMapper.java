package com.gec.ai_agent_ctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gec.ai_agent_ctf.entity.CtfQuestion;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CtfQuestionMapper extends BaseMapper<CtfQuestion> {
}
