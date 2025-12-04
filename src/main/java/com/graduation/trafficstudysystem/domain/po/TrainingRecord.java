package com.graduation.trafficstudysystem.domain.po;

import java.time.LocalDateTime;

/**
 * 訓練記録エンティティクラス
 */
public class TrainingRecord {
    
    /**
     * 主キーID
     */
    private Long id;
    
    /**
     * 学生ID
     */
    private Long studentId;
    
    /**
     * 訓練日
     */
    private LocalDateTime trainingDate;
    
    /**
     * 訓練項目数
     */
    private Integer itemNum;
    
    /**
     * スコア
     */
    private Integer score;
    
    /**
     * 訓練時間（秒）
     */
    private Integer trainingDuration;
    
    /**
     * 作成日時
     */
    private LocalDateTime createTime;

    public TrainingRecord() {
    }

    public TrainingRecord(Long id, Long studentId, LocalDateTime trainingDate, 
                          Integer itemNum, Integer score, Integer trainingDuration, 
                          LocalDateTime createTime) {
        this.id = id;
        this.studentId = studentId;
        this.trainingDate = trainingDate;
        this.itemNum = itemNum;
        this.score = score;
        this.trainingDuration = trainingDuration;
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

    public LocalDateTime getTrainingDate() {
        return trainingDate;
    }

    public void setTrainingDate(LocalDateTime trainingDate) {
        this.trainingDate = trainingDate;
    }

    public Integer getItemNum() {
        return itemNum;
    }

    public void setItemNum(Integer itemNum) {
        this.itemNum = itemNum;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Integer getTrainingDuration() {
        return trainingDuration;
    }

    public void setTrainingDuration(Integer trainingDuration) {
        this.trainingDuration = trainingDuration;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "TrainingRecord{" +
                "id=" + id +
                ", studentId=" + studentId +
                ", trainingDate=" + trainingDate +
                ", itemNum=" + itemNum +
                ", score=" + score +
                ", trainingDuration=" + trainingDuration +
                ", createTime=" + createTime +
                '}';
    }
}