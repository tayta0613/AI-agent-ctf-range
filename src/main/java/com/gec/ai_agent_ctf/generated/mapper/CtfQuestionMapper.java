package com.gec.ai_agent_ctf.generated.mapper;

import com.gec.ai_agent_ctf.generated.entity.CtfQuestion;
import com.gec.ai_agent_ctf.generated.entity.CtfQuestionExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface CtfQuestionMapper {
    long countByExample(CtfQuestionExample example);

    int deleteByExample(CtfQuestionExample example);

    int deleteByPrimaryKey(Long id);

    int insert(CtfQuestion row);

    int insertSelective(CtfQuestion row);

    List<CtfQuestion> selectByExample(CtfQuestionExample example);

    CtfQuestion selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("row") CtfQuestion row, @Param("example") CtfQuestionExample example);

    int updateByExample(@Param("row") CtfQuestion row, @Param("example") CtfQuestionExample example);

    int updateByPrimaryKeySelective(CtfQuestion row);

    int updateByPrimaryKey(CtfQuestion row);
}