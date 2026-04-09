package com.gec.ai_agent_ctf.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("ctf_question")
public class CtfQuestion {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String category;
    private String difficulty;
    private String description;
    private String flag;
    private String dockerfile;
    @TableField("docker_compose")
    private String dockerCompose;
    private String writeup;
    private String deploymentPath;
    private Integer containerPort;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
