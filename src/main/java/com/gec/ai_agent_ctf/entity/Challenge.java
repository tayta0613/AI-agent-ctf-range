package com.gec.ai_agent_ctf.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("challenge")
public class Challenge {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private Long questionId;
    private String containerId;
    private String containerPort;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
