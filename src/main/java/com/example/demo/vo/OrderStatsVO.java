package com.example.demo.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;
import java.util.Map;

@Schema(description = "工单统计结果")
public class OrderStatsVO {

    @Schema(description = "工单总数")
    private int total;

    @Schema(description = "按类型统计")
    private List<Map<String, Object>> typeStats;

    @Schema(description = "按状态统计")
    private List<Map<String, Object>> statusStats;

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }
    public List<Map<String, Object>> getTypeStats() { return typeStats; }
    public void setTypeStats(List<Map<String, Object>> typeStats) { this.typeStats = typeStats; }
    public List<Map<String, Object>> getStatusStats() { return statusStats; }
    public void setStatusStats(List<Map<String, Object>> statusStats) { this.statusStats = statusStats; }
}
