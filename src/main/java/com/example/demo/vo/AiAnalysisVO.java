package com.example.demo.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "AI分析结果")
public class AiAnalysisVO {

    @Schema(description = "工单摘要")
    private String summary;

    @Schema(description = "紧急程度：LOW/MEDIUM/HIGH")
    private String urgency;

    @Schema(description = "关键词列表")
    private List<String> keywords;

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getUrgency() { return urgency; }
    public void setUrgency(String urgency) { this.urgency = urgency; }
    public List<String> getKeywords() { return keywords; }
    public void setKeywords(List<String> keywords) { this.keywords = keywords; }
}
