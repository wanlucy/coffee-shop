package com.wbu.coffee.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DailyReport {
    private Long id;
    private LocalDate reportDate;
    private Integer orderCount;
    private BigDecimal totalAmount;
    private String topCategory;
    private String statDetail;
    private String aiSummary;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getReportDate() { return reportDate; }
    public void setReportDate(LocalDate reportDate) { this.reportDate = reportDate; }
    public Integer getOrderCount() { return orderCount; }
    public void setOrderCount(Integer orderCount) { this.orderCount = orderCount; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public String getTopCategory() { return topCategory; }
    public void setTopCategory(String topCategory) { this.topCategory = topCategory; }
    public String getStatDetail() { return statDetail; }
    public void setStatDetail(String statDetail) { this.statDetail = statDetail; }
    public String getAiSummary() { return aiSummary; }
    public void setAiSummary(String aiSummary) { this.aiSummary = aiSummary; }
}
