package com.gec.ai_agent_ctf.generated.mapper;

import com.gec.ai_agent_ctf.generated.entity.Challenge;
import com.gec.ai_agent_ctf.generated.entity.ChallengeExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ChallengeMapper {
    long countByExample(ChallengeExample example);

    int deleteByExample(ChallengeExample example);

    int deleteByPrimaryKey(Long id);

    int insert(Challenge row);

    int insertSelective(Challenge row);

    List<Challenge> selectByExample(ChallengeExample example);

    Challenge selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("row") Challenge row, @Param("example") ChallengeExample example);

    int updateByExample(@Param("row") Challenge row, @Param("example") ChallengeExample example);

    int updateByPrimaryKeySelective(Challenge row);

    int updateByPrimaryKey(Challenge row);
}