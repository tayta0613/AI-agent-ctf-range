package com.gec.ai_agent_ctf.mapper;

import com.gec.ai_agent_ctf.entity.SubmitRecord;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface SubmitRecordMapper {

    @Select("SELECT * FROM submit_record WHERE user_id = #{userId} ORDER BY submit_time DESC LIMIT 50")
    List<SubmitRecord> selectByUserId(@Param("userId") Long userId);

    @Select("SELECT DISTINCT question_id FROM submit_record WHERE user_id = #{userId} AND correct = 1")
    List<Long> selectSolvedQuestionIds(@Param("userId") Long userId);

    @Select("SELECT COUNT(DISTINCT question_id) FROM submit_record WHERE user_id = #{userId} AND correct = 1")
    Integer selectSolvedCount(@Param("userId") Long userId);

    @Select("SELECT COALESCE(SUM(score), 0) FROM submit_record WHERE user_id = #{userId} AND correct = 1")
    Integer selectTotalScore(@Param("userId") Long userId);

    @Select("SELECT COUNT(*) FROM submit_record WHERE user_id = #{userId}")
    Integer selectTotalAttempts(@Param("userId") Long userId);

    @Select("SELECT COUNT(*) FROM submit_record WHERE user_id = #{userId} AND correct = 1")
    Integer selectCorrectCount(@Param("userId") Long userId);

    @Select("SELECT COALESCE(AVG(time_spent), 0) FROM submit_record WHERE user_id = #{userId}")
    Double selectAvgTime(@Param("userId") Long userId);

    @Insert("INSERT INTO submit_record (user_id, question_id, answer, correct, score, time_spent, submit_time) " +
            "VALUES (#{userId}, #{questionId}, #{answer}, #{correct}, #{score}, #{timeSpent}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(SubmitRecord record);
}
