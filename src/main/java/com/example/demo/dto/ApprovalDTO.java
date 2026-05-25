package com.example.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "审批请求参数")
public class ApprovalDTO {

    @Schema(description = "工单ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long orderId;

    @Schema(description = "审批操作：APPROVE/REJECT", allowableValues = {"APPROVE", "REJECT"}, requiredMode = Schema.RequiredMode.REQUIRED)
    private String action;

    @Schema(description = "审批意见")
    private String comment;

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}
