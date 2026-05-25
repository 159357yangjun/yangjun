package com.example.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "AI分析请求参数")
public class AiAnalysisDTO {

    @Schema(description = "工单标题")
    private String title;

    @Schema(description = "工单类型：LEAVE/REPAIR/FINANCE")
    private String type;

    @Schema(description = "工单描述")
    private String description;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
