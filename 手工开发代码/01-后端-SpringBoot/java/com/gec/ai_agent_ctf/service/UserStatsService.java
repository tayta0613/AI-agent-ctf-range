package com.gec.ai_agent_ctf.service;

import com.gec.ai_agent_ctf.entity.CategoryStats;
import com.gec.ai_agent_ctf.entity.SubmitRecord;
import com.gec.ai_agent_ctf.entity.UserStats;
import java.util.List;

public interface UserStatsService {

    UserStats getUserStats(Long userId);

    List<SubmitRecord> getUserSubmitRecords(Long userId);

    List<CategoryStats> getCategoryStats(Long userId);

    UserStats getAbilityData(Long userId);
}
