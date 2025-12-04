package com.graduation.trafficstudysystem.domain.po;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * レポート（報告）エンティティ
 */
public class Report {
    
    /**
     * 自動採番ID
     */
    private Long id;
    
    /**
     * 学生ID
     */
    private Long studentId;
    
    /**
     * レポート番号
     */
    private String reportNum;
    
    /**
     * 訓練回数
     */
    private Integer trainingNum;
    
    /**
     * 平均スコア
     */
    private BigDecimal accuracyScore;
    
    /**
     * 正答率
     */
    private BigDecimal accuracyRate;
    
    /**
     * 生成日時
     */
    private LocalDateTime generateDate;
    
    /**
     * PDFファイルURL
     */
    private String pdfUrl;
    
    /**
     * 要約内容
     */
    private String abstractContent;
    
    /**
     * 作成日時
     */
    private LocalDateTime createTime;

    public Report() {
    }

    public Report(Long id, Long studentId, String reportNum, Integer trainingNum, 
                  BigDecimal accuracyScore, BigDecimal accuracyRate, LocalDateTime generateDate, 
                  String pdfUrl, String abstractContent, LocalDateTime createTime) {
        this.id = id;
        this.studentId = studentId;
        this.reportNum = reportNum;
        this.trainingNum = trainingNum;
        this.accuracyScore = accuracyScore;
        this.accuracyRate = accuracyRate;
        this.generateDate = generateDate;
        this.pdfUrl = pdfUrl;
        this.abstractContent = abstractContent;
        this.createTime = createTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getReportNum() {
        return reportNum;
    }

    public void setReportNum(String reportNum) {
        this.reportNum = reportNum;
    }

    public Integer getTrainingNum() {
        return trainingNum;
    }

    public void setTrainingNum(Integer trainingNum) {
        this.trainingNum = trainingNum;
    }

    public BigDecimal getAccuracyScore() {
        return accuracyScore;
    }

    public void setAccuracyScore(BigDecimal accuracyScore) {
        this.accuracyScore = accuracyScore;
    }

    public BigDecimal getAccuracyRate() {
        return accuracyRate;
    }

    public void setAccuracyRate(BigDecimal accuracyRate) {
        this.accuracyRate = accuracyRate;
    }

    public LocalDateTime getGenerateDate() {
        return generateDate;
    }

    public void setGenerateDate(LocalDateTime generateDate) {
        this.generateDate = generateDate;
    }

    public String getPdfUrl() {
        return pdfUrl;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }

    public String getAbstractContent() {
        return abstractContent;
    }

    public void setAbstractContent(String abstractContent) {
        this.abstractContent = abstractContent;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "Report{" +
                "id=" + id +
                ", studentId=" + studentId +
                ", reportNum='" + reportNum + '\'' +
                ", trainingNum=" + trainingNum +
                ", accuracyScore=" + accuracyScore +
                ", accuracyRate=" + accuracyRate +
                ", generateDate=" + generateDate +
                ", pdfUrl='" + pdfUrl + '\'' +
                ", abstractContent='" + abstractContent + '\'' +
                ", createTime=" + createTime +
                '}';
    }
}