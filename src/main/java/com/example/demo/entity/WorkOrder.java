package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("work_order")
public class WorkOrder {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String type;
    private String description;
    private String status;
    private String urgency;
    private String summary;
    private String keywords;
    @TableField("creator_id")
    private Long creatorId;
    @TableField("assignee_id")
    private Long assigneeId;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    @TableField(exist = false)
    private String creatorName;
    @TableField(exist = false)
    private String assigneeName;
}
