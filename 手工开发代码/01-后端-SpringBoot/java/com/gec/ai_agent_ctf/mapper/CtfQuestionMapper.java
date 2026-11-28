package com.gec.ai_agent_ctf.mapper;

import com.gec.ai_agent_ctf.entity.CtfQuestion;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface CtfQuestionMapper {

    List<CtfQuestion> selectAll();

    CtfQuestion selectById(@Param("id") Long id);

    List<CtfQuestion> selectByCategory(@Param("category") String category);

    List<CtfQuestion> selectByDifficulty(@Param("difficulty") String difficulty);

    int insert(CtfQuestion question);

    int update(CtfQuestion question);

    int deleteById(@Param("id") Long id);
}
