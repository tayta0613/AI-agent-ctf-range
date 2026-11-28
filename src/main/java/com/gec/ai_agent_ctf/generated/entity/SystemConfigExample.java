package com.gec.ai_agent_ctf.generated.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SystemConfigExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public SystemConfigExample() {
        oredCriteria = new ArrayList<>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andIdIsNull() {
            addCriterion("ID is null");
            return (Criteria) this;
        }

        public Criteria andIdIsNotNull() {
            addCriterion("ID is not null");
            return (Criteria) this;
        }

        public Criteria andIdEqualTo(Long value) {
            addCriterion("ID =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(Long value) {
            addCriterion("ID <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(Long value) {
            addCriterion("ID >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(Long value) {
            addCriterion("ID >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(Long value) {
            addCriterion("ID <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(Long value) {
            addCriterion("ID <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<Long> values) {
            addCriterion("ID in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<Long> values) {
            addCriterion("ID not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(Long value1, Long value2) {
            addCriterion("ID between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(Long value1, Long value2) {
            addCriterion("ID not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andSiteNameIsNull() {
            addCriterion("SITE_NAME is null");
            return (Criteria) this;
        }

        public Criteria andSiteNameIsNotNull() {
            addCriterion("SITE_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andSiteNameEqualTo(String value) {
            addCriterion("SITE_NAME =", value, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameNotEqualTo(String value) {
            addCriterion("SITE_NAME <>", value, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameGreaterThan(String value) {
            addCriterion("SITE_NAME >", value, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameGreaterThanOrEqualTo(String value) {
            addCriterion("SITE_NAME >=", value, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameLessThan(String value) {
            addCriterion("SITE_NAME <", value, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameLessThanOrEqualTo(String value) {
            addCriterion("SITE_NAME <=", value, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameLike(String value) {
            addCriterion("SITE_NAME like", value, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameNotLike(String value) {
            addCriterion("SITE_NAME not like", value, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameIn(List<String> values) {
            addCriterion("SITE_NAME in", values, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameNotIn(List<String> values) {
            addCriterion("SITE_NAME not in", values, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameBetween(String value1, String value2) {
            addCriterion("SITE_NAME between", value1, value2, "siteName");
            return (Criteria) this;
        }

        public Criteria andSiteNameNotBetween(String value1, String value2) {
            addCriterion("SITE_NAME not between", value1, value2, "siteName");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyIsNull() {
            addCriterion("AI_API_KEY is null");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyIsNotNull() {
            addCriterion("AI_API_KEY is not null");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyEqualTo(String value) {
            addCriterion("AI_API_KEY =", value, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyNotEqualTo(String value) {
            addCriterion("AI_API_KEY <>", value, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyGreaterThan(String value) {
            addCriterion("AI_API_KEY >", value, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyGreaterThanOrEqualTo(String value) {
            addCriterion("AI_API_KEY >=", value, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyLessThan(String value) {
            addCriterion("AI_API_KEY <", value, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyLessThanOrEqualTo(String value) {
            addCriterion("AI_API_KEY <=", value, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyLike(String value) {
            addCriterion("AI_API_KEY like", value, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyNotLike(String value) {
            addCriterion("AI_API_KEY not like", value, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyIn(List<String> values) {
            addCriterion("AI_API_KEY in", values, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyNotIn(List<String> values) {
            addCriterion("AI_API_KEY not in", values, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyBetween(String value1, String value2) {
            addCriterion("AI_API_KEY between", value1, value2, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andAiApiKeyNotBetween(String value1, String value2) {
            addCriterion("AI_API_KEY not between", value1, value2, "aiApiKey");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutIsNull() {
            addCriterion("CONTAINER_TIMEOUT is null");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutIsNotNull() {
            addCriterion("CONTAINER_TIMEOUT is not null");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutEqualTo(Integer value) {
            addCriterion("CONTAINER_TIMEOUT =", value, "containerTimeout");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutNotEqualTo(Integer value) {
            addCriterion("CONTAINER_TIMEOUT <>", value, "containerTimeout");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutGreaterThan(Integer value) {
            addCriterion("CONTAINER_TIMEOUT >", value, "containerTimeout");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutGreaterThanOrEqualTo(Integer value) {
            addCriterion("CONTAINER_TIMEOUT >=", value, "containerTimeout");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutLessThan(Integer value) {
            addCriterion("CONTAINER_TIMEOUT <", value, "containerTimeout");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutLessThanOrEqualTo(Integer value) {
            addCriterion("CONTAINER_TIMEOUT <=", value, "containerTimeout");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutIn(List<Integer> values) {
            addCriterion("CONTAINER_TIMEOUT in", values, "containerTimeout");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutNotIn(List<Integer> values) {
            addCriterion("CONTAINER_TIMEOUT not in", values, "containerTimeout");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutBetween(Integer value1, Integer value2) {
            addCriterion("CONTAINER_TIMEOUT between", value1, value2, "containerTimeout");
            return (Criteria) this;
        }

        public Criteria andContainerTimeoutNotBetween(Integer value1, Integer value2) {
            addCriterion("CONTAINER_TIMEOUT not between", value1, value2, "containerTimeout");
            return (Criteria) this;
        }

        public Criteria andContainerCpuIsNull() {
            addCriterion("CONTAINER_CPU is null");
            return (Criteria) this;
        }

        public Criteria andContainerCpuIsNotNull() {
            addCriterion("CONTAINER_CPU is not null");
            return (Criteria) this;
        }

        public Criteria andContainerCpuEqualTo(String value) {
            addCriterion("CONTAINER_CPU =", value, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuNotEqualTo(String value) {
            addCriterion("CONTAINER_CPU <>", value, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuGreaterThan(String value) {
            addCriterion("CONTAINER_CPU >", value, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuGreaterThanOrEqualTo(String value) {
            addCriterion("CONTAINER_CPU >=", value, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuLessThan(String value) {
            addCriterion("CONTAINER_CPU <", value, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuLessThanOrEqualTo(String value) {
            addCriterion("CONTAINER_CPU <=", value, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuLike(String value) {
            addCriterion("CONTAINER_CPU like", value, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuNotLike(String value) {
            addCriterion("CONTAINER_CPU not like", value, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuIn(List<String> values) {
            addCriterion("CONTAINER_CPU in", values, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuNotIn(List<String> values) {
            addCriterion("CONTAINER_CPU not in", values, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuBetween(String value1, String value2) {
            addCriterion("CONTAINER_CPU between", value1, value2, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerCpuNotBetween(String value1, String value2) {
            addCriterion("CONTAINER_CPU not between", value1, value2, "containerCpu");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryIsNull() {
            addCriterion("CONTAINER_MEMORY is null");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryIsNotNull() {
            addCriterion("CONTAINER_MEMORY is not null");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryEqualTo(String value) {
            addCriterion("CONTAINER_MEMORY =", value, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryNotEqualTo(String value) {
            addCriterion("CONTAINER_MEMORY <>", value, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryGreaterThan(String value) {
            addCriterion("CONTAINER_MEMORY >", value, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryGreaterThanOrEqualTo(String value) {
            addCriterion("CONTAINER_MEMORY >=", value, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryLessThan(String value) {
            addCriterion("CONTAINER_MEMORY <", value, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryLessThanOrEqualTo(String value) {
            addCriterion("CONTAINER_MEMORY <=", value, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryLike(String value) {
            addCriterion("CONTAINER_MEMORY like", value, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryNotLike(String value) {
            addCriterion("CONTAINER_MEMORY not like", value, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryIn(List<String> values) {
            addCriterion("CONTAINER_MEMORY in", values, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryNotIn(List<String> values) {
            addCriterion("CONTAINER_MEMORY not in", values, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryBetween(String value1, String value2) {
            addCriterion("CONTAINER_MEMORY between", value1, value2, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andContainerMemoryNotBetween(String value1, String value2) {
            addCriterion("CONTAINER_MEMORY not between", value1, value2, "containerMemory");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableIsNull() {
            addCriterion("AI_GENERATE_ENABLE is null");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableIsNotNull() {
            addCriterion("AI_GENERATE_ENABLE is not null");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableEqualTo(Boolean value) {
            addCriterion("AI_GENERATE_ENABLE =", value, "aiGenerateEnable");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableNotEqualTo(Boolean value) {
            addCriterion("AI_GENERATE_ENABLE <>", value, "aiGenerateEnable");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableGreaterThan(Boolean value) {
            addCriterion("AI_GENERATE_ENABLE >", value, "aiGenerateEnable");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableGreaterThanOrEqualTo(Boolean value) {
            addCriterion("AI_GENERATE_ENABLE >=", value, "aiGenerateEnable");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableLessThan(Boolean value) {
            addCriterion("AI_GENERATE_ENABLE <", value, "aiGenerateEnable");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableLessThanOrEqualTo(Boolean value) {
            addCriterion("AI_GENERATE_ENABLE <=", value, "aiGenerateEnable");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableIn(List<Boolean> values) {
            addCriterion("AI_GENERATE_ENABLE in", values, "aiGenerateEnable");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableNotIn(List<Boolean> values) {
            addCriterion("AI_GENERATE_ENABLE not in", values, "aiGenerateEnable");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableBetween(Boolean value1, Boolean value2) {
            addCriterion("AI_GENERATE_ENABLE between", value1, value2, "aiGenerateEnable");
            return (Criteria) this;
        }

        public Criteria andAiGenerateEnableNotBetween(Boolean value1, Boolean value2) {
            addCriterion("AI_GENERATE_ENABLE not between", value1, value2, "aiGenerateEnable");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableIsNull() {
            addCriterion("AI_ASSIST_ENABLE is null");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableIsNotNull() {
            addCriterion("AI_ASSIST_ENABLE is not null");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableEqualTo(Boolean value) {
            addCriterion("AI_ASSIST_ENABLE =", value, "aiAssistEnable");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableNotEqualTo(Boolean value) {
            addCriterion("AI_ASSIST_ENABLE <>", value, "aiAssistEnable");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableGreaterThan(Boolean value) {
            addCriterion("AI_ASSIST_ENABLE >", value, "aiAssistEnable");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableGreaterThanOrEqualTo(Boolean value) {
            addCriterion("AI_ASSIST_ENABLE >=", value, "aiAssistEnable");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableLessThan(Boolean value) {
            addCriterion("AI_ASSIST_ENABLE <", value, "aiAssistEnable");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableLessThanOrEqualTo(Boolean value) {
            addCriterion("AI_ASSIST_ENABLE <=", value, "aiAssistEnable");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableIn(List<Boolean> values) {
            addCriterion("AI_ASSIST_ENABLE in", values, "aiAssistEnable");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableNotIn(List<Boolean> values) {
            addCriterion("AI_ASSIST_ENABLE not in", values, "aiAssistEnable");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableBetween(Boolean value1, Boolean value2) {
            addCriterion("AI_ASSIST_ENABLE between", value1, value2, "aiAssistEnable");
            return (Criteria) this;
        }

        public Criteria andAiAssistEnableNotBetween(Boolean value1, Boolean value2) {
            addCriterion("AI_ASSIST_ENABLE not between", value1, value2, "aiAssistEnable");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIsNull() {
            addCriterion("CREATE_TIME is null");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIsNotNull() {
            addCriterion("CREATE_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andCreateTimeEqualTo(Date value) {
            addCriterion("CREATE_TIME =", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotEqualTo(Date value) {
            addCriterion("CREATE_TIME <>", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeGreaterThan(Date value) {
            addCriterion("CREATE_TIME >", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeGreaterThanOrEqualTo(Date value) {
            addCriterion("CREATE_TIME >=", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeLessThan(Date value) {
            addCriterion("CREATE_TIME <", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeLessThanOrEqualTo(Date value) {
            addCriterion("CREATE_TIME <=", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIn(List<Date> values) {
            addCriterion("CREATE_TIME in", values, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotIn(List<Date> values) {
            addCriterion("CREATE_TIME not in", values, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeBetween(Date value1, Date value2) {
            addCriterion("CREATE_TIME between", value1, value2, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotBetween(Date value1, Date value2) {
            addCriterion("CREATE_TIME not between", value1, value2, "createTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeIsNull() {
            addCriterion("UPDATE_TIME is null");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeIsNotNull() {
            addCriterion("UPDATE_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeEqualTo(Date value) {
            addCriterion("UPDATE_TIME =", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeNotEqualTo(Date value) {
            addCriterion("UPDATE_TIME <>", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeGreaterThan(Date value) {
            addCriterion("UPDATE_TIME >", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeGreaterThanOrEqualTo(Date value) {
            addCriterion("UPDATE_TIME >=", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeLessThan(Date value) {
            addCriterion("UPDATE_TIME <", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeLessThanOrEqualTo(Date value) {
            addCriterion("UPDATE_TIME <=", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeIn(List<Date> values) {
            addCriterion("UPDATE_TIME in", values, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeNotIn(List<Date> values) {
            addCriterion("UPDATE_TIME not in", values, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeBetween(Date value1, Date value2) {
            addCriterion("UPDATE_TIME between", value1, value2, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeNotBetween(Date value1, Date value2) {
            addCriterion("UPDATE_TIME not between", value1, value2, "updateTime");
            return (Criteria) this;
        }
    }

    public static class Criteria extends GeneratedCriteria {
        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}