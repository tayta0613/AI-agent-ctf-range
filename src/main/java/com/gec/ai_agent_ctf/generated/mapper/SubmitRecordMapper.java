package com.gec.ai_agent_ctf.generated.mapper;

import com.gec.ai_agent_ctf.generated.entity.SubmitRecord;
import com.gec.ai_agent_ctf.generated.entity.SubmitRecordExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SubmitRecordMapper {
    long countByExample(SubmitRecordExample example);

    int deleteByExample(SubmitRecordExample example);

    int deleteByPrimaryKey(Long id);

    int insert(SubmitRecord row);

    int insertSelective(SubmitRecord row);

    List<SubmitRecord> selectByExample(SubmitRecordExample example);

    SubmitRecord selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("row") SubmitRecord row, @Param("example") SubmitRecordExample example);

    int updateByExample(@Param("row") SubmitRecord row, @Param("example") SubmitRecordExample example);

    int updateByPrimaryKeySelective(SubmitRecord row);

    int updateByPrimaryKey(SubmitRecord row);
}