package com.gec.ai_agent_ctf.generated.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CtfQuestionExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public CtfQuestionExample() {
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

        public Criteria andTitleIsNull() {
            addCriterion("TITLE is null");
            return (Criteria) this;
        }

        public Criteria andTitleIsNotNull() {
            addCriterion("TITLE is not null");
            return (Criteria) this;
        }

        public Criteria andTitleEqualTo(String value) {
            addCriterion("TITLE =", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleNotEqualTo(String value) {
            addCriterion("TITLE <>", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleGreaterThan(String value) {
            addCriterion("TITLE >", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleGreaterThanOrEqualTo(String value) {
            addCriterion("TITLE >=", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleLessThan(String value) {
            addCriterion("TITLE <", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleLessThanOrEqualTo(String value) {
            addCriterion("TITLE <=", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleLike(String value) {
            addCriterion("TITLE like", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleNotLike(String value) {
            addCriterion("TITLE not like", value, "title");
            return (Criteria) this;
        }

        public Criteria andTitleIn(List<String> values) {
            addCriterion("TITLE in", values, "title");
            return (Criteria) this;
        }

        public Criteria andTitleNotIn(List<String> values) {
            addCriterion("TITLE not in", values, "title");
            return (Criteria) this;
        }

        public Criteria andTitleBetween(String value1, String value2) {
            addCriterion("TITLE between", value1, value2, "title");
            return (Criteria) this;
        }

        public Criteria andTitleNotBetween(String value1, String value2) {
            addCriterion("TITLE not between", value1, value2, "title");
            return (Criteria) this;
        }

        public Criteria andCategoryIsNull() {
            addCriterion("CATEGORY is null");
            return (Criteria) this;
        }

        public Criteria andCategoryIsNotNull() {
            addCriterion("CATEGORY is not null");
            return (Criteria) this;
        }

        public Criteria andCategoryEqualTo(String value) {
            addCriterion("CATEGORY =", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryNotEqualTo(String value) {
            addCriterion("CATEGORY <>", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryGreaterThan(String value) {
            addCriterion("CATEGORY >", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryGreaterThanOrEqualTo(String value) {
            addCriterion("CATEGORY >=", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryLessThan(String value) {
            addCriterion("CATEGORY <", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryLessThanOrEqualTo(String value) {
            addCriterion("CATEGORY <=", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryLike(String value) {
            addCriterion("CATEGORY like", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryNotLike(String value) {
            addCriterion("CATEGORY not like", value, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryIn(List<String> values) {
            addCriterion("CATEGORY in", values, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryNotIn(List<String> values) {
            addCriterion("CATEGORY not in", values, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryBetween(String value1, String value2) {
            addCriterion("CATEGORY between", value1, value2, "category");
            return (Criteria) this;
        }

        public Criteria andCategoryNotBetween(String value1, String value2) {
            addCriterion("CATEGORY not between", value1, value2, "category");
            return (Criteria) this;
        }

        public Criteria andDifficultyIsNull() {
            addCriterion("DIFFICULTY is null");
            return (Criteria) this;
        }

        public Criteria andDifficultyIsNotNull() {
            addCriterion("DIFFICULTY is not null");
            return (Criteria) this;
        }

        public Criteria andDifficultyEqualTo(String value) {
            addCriterion("DIFFICULTY =", value, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyNotEqualTo(String value) {
            addCriterion("DIFFICULTY <>", value, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyGreaterThan(String value) {
            addCriterion("DIFFICULTY >", value, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyGreaterThanOrEqualTo(String value) {
            addCriterion("DIFFICULTY >=", value, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyLessThan(String value) {
            addCriterion("DIFFICULTY <", value, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyLessThanOrEqualTo(String value) {
            addCriterion("DIFFICULTY <=", value, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyLike(String value) {
            addCriterion("DIFFICULTY like", value, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyNotLike(String value) {
            addCriterion("DIFFICULTY not like", value, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyIn(List<String> values) {
            addCriterion("DIFFICULTY in", values, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyNotIn(List<String> values) {
            addCriterion("DIFFICULTY not in", values, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyBetween(String value1, String value2) {
            addCriterion("DIFFICULTY between", value1, value2, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDifficultyNotBetween(String value1, String value2) {
            addCriterion("DIFFICULTY not between", value1, value2, "difficulty");
            return (Criteria) this;
        }

        public Criteria andDescriptionIsNull() {
            addCriterion("DESCRIPTION is null");
            return (Criteria) this;
        }

        public Criteria andDescriptionIsNotNull() {
            addCriterion("DESCRIPTION is not null");
            return (Criteria) this;
        }

        public Criteria andDescriptionEqualTo(String value) {
            addCriterion("DESCRIPTION =", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionNotEqualTo(String value) {
            addCriterion("DESCRIPTION <>", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionGreaterThan(String value) {
            addCriterion("DESCRIPTION >", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionGreaterThanOrEqualTo(String value) {
            addCriterion("DESCRIPTION >=", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionLessThan(String value) {
            addCriterion("DESCRIPTION <", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionLessThanOrEqualTo(String value) {
            addCriterion("DESCRIPTION <=", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionLike(String value) {
            addCriterion("DESCRIPTION like", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionNotLike(String value) {
            addCriterion("DESCRIPTION not like", value, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionIn(List<String> values) {
            addCriterion("DESCRIPTION in", values, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionNotIn(List<String> values) {
            addCriterion("DESCRIPTION not in", values, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionBetween(String value1, String value2) {
            addCriterion("DESCRIPTION between", value1, value2, "description");
            return (Criteria) this;
        }

        public Criteria andDescriptionNotBetween(String value1, String value2) {
            addCriterion("DESCRIPTION not between", value1, value2, "description");
            return (Criteria) this;
        }

        public Criteria andFlagIsNull() {
            addCriterion("FLAG is null");
            return (Criteria) this;
        }

        public Criteria andFlagIsNotNull() {
            addCriterion("FLAG is not null");
            return (Criteria) this;
        }

        public Criteria andFlagEqualTo(String value) {
            addCriterion("FLAG =", value, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagNotEqualTo(String value) {
            addCriterion("FLAG <>", value, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagGreaterThan(String value) {
            addCriterion("FLAG >", value, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagGreaterThanOrEqualTo(String value) {
            addCriterion("FLAG >=", value, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagLessThan(String value) {
            addCriterion("FLAG <", value, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagLessThanOrEqualTo(String value) {
            addCriterion("FLAG <=", value, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagLike(String value) {
            addCriterion("FLAG like", value, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagNotLike(String value) {
            addCriterion("FLAG not like", value, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagIn(List<String> values) {
            addCriterion("FLAG in", values, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagNotIn(List<String> values) {
            addCriterion("FLAG not in", values, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagBetween(String value1, String value2) {
            addCriterion("FLAG between", value1, value2, "flag");
            return (Criteria) this;
        }

        public Criteria andFlagNotBetween(String value1, String value2) {
            addCriterion("FLAG not between", value1, value2, "flag");
            return (Criteria) this;
        }

        public Criteria andScoreIsNull() {
            addCriterion("SCORE is null");
            return (Criteria) this;
        }

        public Criteria andScoreIsNotNull() {
            addCriterion("SCORE is not null");
            return (Criteria) this;
        }

        public Criteria andScoreEqualTo(Integer value) {
            addCriterion("SCORE =", value, "score");
            return (Criteria) this;
        }

        public Criteria andScoreNotEqualTo(Integer value) {
            addCriterion("SCORE <>", value, "score");
            return (Criteria) this;
        }

        public Criteria andScoreGreaterThan(Integer value) {
            addCriterion("SCORE >", value, "score");
            return (Criteria) this;
        }

        public Criteria andScoreGreaterThanOrEqualTo(Integer value) {
            addCriterion("SCORE >=", value, "score");
            return (Criteria) this;
        }

        public Criteria andScoreLessThan(Integer value) {
            addCriterion("SCORE <", value, "score");
            return (Criteria) this;
        }

        public Criteria andScoreLessThanOrEqualTo(Integer value) {
            addCriterion("SCORE <=", value, "score");
            return (Criteria) this;
        }

        public Criteria andScoreIn(List<Integer> values) {
            addCriterion("SCORE in", values, "score");
            return (Criteria) this;
        }

        public Criteria andScoreNotIn(List<Integer> values) {
            addCriterion("SCORE not in", values, "score");
            return (Criteria) this;
        }

        public Criteria andScoreBetween(Integer value1, Integer value2) {
            addCriterion("SCORE between", value1, value2, "score");
            return (Criteria) this;
        }

        public Criteria andScoreNotBetween(Integer value1, Integer value2) {
            addCriterion("SCORE not between", value1, value2, "score");
            return (Criteria) this;
        }

        public Criteria andDockerfileIsNull() {
            addCriterion("DOCKERFILE is null");
            return (Criteria) this;
        }

        public Criteria andDockerfileIsNotNull() {
            addCriterion("DOCKERFILE is not null");
            return (Criteria) this;
        }

        public Criteria andDockerfileEqualTo(String value) {
            addCriterion("DOCKERFILE =", value, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileNotEqualTo(String value) {
            addCriterion("DOCKERFILE <>", value, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileGreaterThan(String value) {
            addCriterion("DOCKERFILE >", value, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileGreaterThanOrEqualTo(String value) {
            addCriterion("DOCKERFILE >=", value, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileLessThan(String value) {
            addCriterion("DOCKERFILE <", value, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileLessThanOrEqualTo(String value) {
            addCriterion("DOCKERFILE <=", value, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileLike(String value) {
            addCriterion("DOCKERFILE like", value, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileNotLike(String value) {
            addCriterion("DOCKERFILE not like", value, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileIn(List<String> values) {
            addCriterion("DOCKERFILE in", values, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileNotIn(List<String> values) {
            addCriterion("DOCKERFILE not in", values, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileBetween(String value1, String value2) {
            addCriterion("DOCKERFILE between", value1, value2, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerfileNotBetween(String value1, String value2) {
            addCriterion("DOCKERFILE not between", value1, value2, "dockerfile");
            return (Criteria) this;
        }

        public Criteria andDockerComposeIsNull() {
            addCriterion("DOCKER_COMPOSE is null");
            return (Criteria) this;
        }

        public Criteria andDockerComposeIsNotNull() {
            addCriterion("DOCKER_COMPOSE is not null");
            return (Criteria) this;
        }

        public Criteria andDockerComposeEqualTo(String value) {
            addCriterion("DOCKER_COMPOSE =", value, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeNotEqualTo(String value) {
            addCriterion("DOCKER_COMPOSE <>", value, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeGreaterThan(String value) {
            addCriterion("DOCKER_COMPOSE >", value, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeGreaterThanOrEqualTo(String value) {
            addCriterion("DOCKER_COMPOSE >=", value, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeLessThan(String value) {
            addCriterion("DOCKER_COMPOSE <", value, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeLessThanOrEqualTo(String value) {
            addCriterion("DOCKER_COMPOSE <=", value, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeLike(String value) {
            addCriterion("DOCKER_COMPOSE like", value, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeNotLike(String value) {
            addCriterion("DOCKER_COMPOSE not like", value, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeIn(List<String> values) {
            addCriterion("DOCKER_COMPOSE in", values, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeNotIn(List<String> values) {
            addCriterion("DOCKER_COMPOSE not in", values, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeBetween(String value1, String value2) {
            addCriterion("DOCKER_COMPOSE between", value1, value2, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andDockerComposeNotBetween(String value1, String value2) {
            addCriterion("DOCKER_COMPOSE not between", value1, value2, "dockerCompose");
            return (Criteria) this;
        }

        public Criteria andWriteupIsNull() {
            addCriterion("WRITEUP is null");
            return (Criteria) this;
        }

        public Criteria andWriteupIsNotNull() {
            addCriterion("WRITEUP is not null");
            return (Criteria) this;
        }

        public Criteria andWriteupEqualTo(String value) {
            addCriterion("WRITEUP =", value, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupNotEqualTo(String value) {
            addCriterion("WRITEUP <>", value, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupGreaterThan(String value) {
            addCriterion("WRITEUP >", value, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupGreaterThanOrEqualTo(String value) {
            addCriterion("WRITEUP >=", value, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupLessThan(String value) {
            addCriterion("WRITEUP <", value, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupLessThanOrEqualTo(String value) {
            addCriterion("WRITEUP <=", value, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupLike(String value) {
            addCriterion("WRITEUP like", value, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupNotLike(String value) {
            addCriterion("WRITEUP not like", value, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupIn(List<String> values) {
            addCriterion("WRITEUP in", values, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupNotIn(List<String> values) {
            addCriterion("WRITEUP not in", values, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupBetween(String value1, String value2) {
            addCriterion("WRITEUP between", value1, value2, "writeup");
            return (Criteria) this;
        }

        public Criteria andWriteupNotBetween(String value1, String value2) {
            addCriterion("WRITEUP not between", value1, value2, "writeup");
            return (Criteria) this;
        }

        public Criteria andHintsIsNull() {
            addCriterion("HINTS is null");
            return (Criteria) this;
        }

        public Criteria andHintsIsNotNull() {
            addCriterion("HINTS is not null");
            return (Criteria) this;
        }

        public Criteria andHintsEqualTo(String value) {
            addCriterion("HINTS =", value, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsNotEqualTo(String value) {
            addCriterion("HINTS <>", value, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsGreaterThan(String value) {
            addCriterion("HINTS >", value, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsGreaterThanOrEqualTo(String value) {
            addCriterion("HINTS >=", value, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsLessThan(String value) {
            addCriterion("HINTS <", value, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsLessThanOrEqualTo(String value) {
            addCriterion("HINTS <=", value, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsLike(String value) {
            addCriterion("HINTS like", value, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsNotLike(String value) {
            addCriterion("HINTS not like", value, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsIn(List<String> values) {
            addCriterion("HINTS in", values, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsNotIn(List<String> values) {
            addCriterion("HINTS not in", values, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsBetween(String value1, String value2) {
            addCriterion("HINTS between", value1, value2, "hints");
            return (Criteria) this;
        }

        public Criteria andHintsNotBetween(String value1, String value2) {
            addCriterion("HINTS not between", value1, value2, "hints");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathIsNull() {
            addCriterion("DEPLOYMENT_PATH is null");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathIsNotNull() {
            addCriterion("DEPLOYMENT_PATH is not null");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathEqualTo(String value) {
            addCriterion("DEPLOYMENT_PATH =", value, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathNotEqualTo(String value) {
            addCriterion("DEPLOYMENT_PATH <>", value, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathGreaterThan(String value) {
            addCriterion("DEPLOYMENT_PATH >", value, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathGreaterThanOrEqualTo(String value) {
            addCriterion("DEPLOYMENT_PATH >=", value, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathLessThan(String value) {
            addCriterion("DEPLOYMENT_PATH <", value, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathLessThanOrEqualTo(String value) {
            addCriterion("DEPLOYMENT_PATH <=", value, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathLike(String value) {
            addCriterion("DEPLOYMENT_PATH like", value, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathNotLike(String value) {
            addCriterion("DEPLOYMENT_PATH not like", value, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathIn(List<String> values) {
            addCriterion("DEPLOYMENT_PATH in", values, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathNotIn(List<String> values) {
            addCriterion("DEPLOYMENT_PATH not in", values, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathBetween(String value1, String value2) {
            addCriterion("DEPLOYMENT_PATH between", value1, value2, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andDeploymentPathNotBetween(String value1, String value2) {
            addCriterion("DEPLOYMENT_PATH not between", value1, value2, "deploymentPath");
            return (Criteria) this;
        }

        public Criteria andContainerPortIsNull() {
            addCriterion("CONTAINER_PORT is null");
            return (Criteria) this;
        }

        public Criteria andContainerPortIsNotNull() {
            addCriterion("CONTAINER_PORT is not null");
            return (Criteria) this;
        }

        public Criteria andContainerPortEqualTo(Integer value) {
            addCriterion("CONTAINER_PORT =", value, "containerPort");
            return (Criteria) this;
        }

        public Criteria andContainerPortNotEqualTo(Integer value) {
            addCriterion("CONTAINER_PORT <>", value, "containerPort");
            return (Criteria) this;
        }

        public Criteria andContainerPortGreaterThan(Integer value) {
            addCriterion("CONTAINER_PORT >", value, "containerPort");
            return (Criteria) this;
        }

        public Criteria andContainerPortGreaterThanOrEqualTo(Integer value) {
            addCriterion("CONTAINER_PORT >=", value, "containerPort");
            return (Criteria) this;
        }

        public Criteria andContainerPortLessThan(Integer value) {
            addCriterion("CONTAINER_PORT <", value, "containerPort");
            return (Criteria) this;
        }

        public Criteria andContainerPortLessThanOrEqualTo(Integer value) {
            addCriterion("CONTAINER_PORT <=", value, "containerPort");
            return (Criteria) this;
        }

        public Criteria andContainerPortIn(List<Integer> values) {
            addCriterion("CONTAINER_PORT in", values, "containerPort");
            return (Criteria) this;
        }

        public Criteria andContainerPortNotIn(List<Integer> values) {
            addCriterion("CONTAINER_PORT not in", values, "containerPort");
            return (Criteria) this;
        }

        public Criteria andContainerPortBetween(Integer value1, Integer value2) {
            addCriterion("CONTAINER_PORT between", value1, value2, "containerPort");
            return (Criteria) this;
        }

        public Criteria andContainerPortNotBetween(Integer value1, Integer value2) {
            addCriterion("CONTAINER_PORT not between", value1, value2, "containerPort");
            return (Criteria) this;
        }

        public Criteria andStatusIsNull() {
            addCriterion("STATUS is null");
            return (Criteria) this;
        }

        public Criteria andStatusIsNotNull() {
            addCriterion("STATUS is not null");
            return (Criteria) this;
        }

        public Criteria andStatusEqualTo(String value) {
            addCriterion("STATUS =", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotEqualTo(String value) {
            addCriterion("STATUS <>", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusGreaterThan(String value) {
            addCriterion("STATUS >", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusGreaterThanOrEqualTo(String value) {
            addCriterion("STATUS >=", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusLessThan(String value) {
            addCriterion("STATUS <", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusLessThanOrEqualTo(String value) {
            addCriterion("STATUS <=", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusLike(String value) {
            addCriterion("STATUS like", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotLike(String value) {
            addCriterion("STATUS not like", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusIn(List<String> values) {
            addCriterion("STATUS in", values, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotIn(List<String> values) {
            addCriterion("STATUS not in", values, "status");
            return (Criteria) this;
        }

        public Criteria andStatusBetween(String value1, String value2) {
            addCriterion("STATUS between", value1, value2, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotBetween(String value1, String value2) {
            addCriterion("STATUS not between", value1, value2, "status");
            return (Criteria) this;
        }

        public Criteria andSolvedCountIsNull() {
            addCriterion("SOLVED_COUNT is null");
            return (Criteria) this;
        }

        public Criteria andSolvedCountIsNotNull() {
            addCriterion("SOLVED_COUNT is not null");
            return (Criteria) this;
        }

        public Criteria andSolvedCountEqualTo(Integer value) {
            addCriterion("SOLVED_COUNT =", value, "solvedCount");
            return (Criteria) this;
        }

        public Criteria andSolvedCountNotEqualTo(Integer value) {
            addCriterion("SOLVED_COUNT <>", value, "solvedCount");
            return (Criteria) this;
        }

        public Criteria andSolvedCountGreaterThan(Integer value) {
            addCriterion("SOLVED_COUNT >", value, "solvedCount");
            return (Criteria) this;
        }

        public Criteria andSolvedCountGreaterThanOrEqualTo(Integer value) {
            addCriterion("SOLVED_COUNT >=", value, "solvedCount");
            return (Criteria) this;
        }

        public Criteria andSolvedCountLessThan(Integer value) {
            addCriterion("SOLVED_COUNT <", value, "solvedCount");
            return (Criteria) this;
        }

        public Criteria andSolvedCountLessThanOrEqualTo(Integer value) {
            addCriterion("SOLVED_COUNT <=", value, "solvedCount");
            return (Criteria) this;
        }

        public Criteria andSolvedCountIn(List<Integer> values) {
            addCriterion("SOLVED_COUNT in", values, "solvedCount");
            return (Criteria) this;
        }

        public Criteria andSolvedCountNotIn(List<Integer> values) {
            addCriterion("SOLVED_COUNT not in", values, "solvedCount");
            return (Criteria) this;
        }

        public Criteria andSolvedCountBetween(Integer value1, Integer value2) {
            addCriterion("SOLVED_COUNT between", value1, value2, "solvedCount");
            return (Criteria) this;
        }

        public Criteria andSolvedCountNotBetween(Integer value1, Integer value2) {
            addCriterion("SOLVED_COUNT not between", value1, value2, "solvedCount");
            return (Criteria) this;
        }

        public Criteria andCreatedAtIsNull() {
            addCriterion("CREATED_AT is null");
            return (Criteria) this;
        }

        public Criteria andCreatedAtIsNotNull() {
            addCriterion("CREATED_AT is not null");
            return (Criteria) this;
        }

        public Criteria andCreatedAtEqualTo(Date value) {
            addCriterion("CREATED_AT =", value, "createdAt");
            return (Criteria) this;
        }

        public Criteria andCreatedAtNotEqualTo(Date value) {
            addCriterion("CREATED_AT <>", value, "createdAt");
            return (Criteria) this;
        }

        public Criteria andCreatedAtGreaterThan(Date value) {
            addCriterion("CREATED_AT >", value, "createdAt");
            return (Criteria) this;
        }

        public Criteria andCreatedAtGreaterThanOrEqualTo(Date value) {
            addCriterion("CREATED_AT >=", value, "createdAt");
            return (Criteria) this;
        }

        public Criteria andCreatedAtLessThan(Date value) {
            addCriterion("CREATED_AT <", value, "createdAt");
            return (Criteria) this;
        }

        public Criteria andCreatedAtLessThanOrEqualTo(Date value) {
            addCriterion("CREATED_AT <=", value, "createdAt");
            return (Criteria) this;
        }

        public Criteria andCreatedAtIn(List<Date> values) {
            addCriterion("CREATED_AT in", values, "createdAt");
            return (Criteria) this;
        }

        public Criteria andCreatedAtNotIn(List<Date> values) {
            addCriterion("CREATED_AT not in", values, "createdAt");
            return (Criteria) this;
        }

        public Criteria andCreatedAtBetween(Date value1, Date value2) {
            addCriterion("CREATED_AT between", value1, value2, "createdAt");
            return (Criteria) this;
        }

        public Criteria andCreatedAtNotBetween(Date value1, Date value2) {
            addCriterion("CREATED_AT not between", value1, value2, "createdAt");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtIsNull() {
            addCriterion("UPDATED_AT is null");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtIsNotNull() {
            addCriterion("UPDATED_AT is not null");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtEqualTo(Date value) {
            addCriterion("UPDATED_AT =", value, "updatedAt");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtNotEqualTo(Date value) {
            addCriterion("UPDATED_AT <>", value, "updatedAt");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtGreaterThan(Date value) {
            addCriterion("UPDATED_AT >", value, "updatedAt");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtGreaterThanOrEqualTo(Date value) {
            addCriterion("UPDATED_AT >=", value, "updatedAt");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtLessThan(Date value) {
            addCriterion("UPDATED_AT <", value, "updatedAt");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtLessThanOrEqualTo(Date value) {
            addCriterion("UPDATED_AT <=", value, "updatedAt");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtIn(List<Date> values) {
            addCriterion("UPDATED_AT in", values, "updatedAt");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtNotIn(List<Date> values) {
            addCriterion("UPDATED_AT not in", values, "updatedAt");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtBetween(Date value1, Date value2) {
            addCriterion("UPDATED_AT between", value1, value2, "updatedAt");
            return (Criteria) this;
        }

        public Criteria andUpdatedAtNotBetween(Date value1, Date value2) {
            addCriterion("UPDATED_AT not between", value1, value2, "updatedAt");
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