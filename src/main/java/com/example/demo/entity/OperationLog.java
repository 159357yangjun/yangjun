package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
//映射
import java.time.LocalDateTime;

@Data//创建实体类
@TableName("operation_log")//表名
public class OperationLog {
    @TableId(type = IdType.AUTO)//主键
    private Long id;// id
    @TableField("user_id")//字段名
    private Long userId;
    private String username;
    private String action;
    private String module;
    private String detail;
    private String ip;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
