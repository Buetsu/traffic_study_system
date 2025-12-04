package com.graduation.trafficstudysystem.domain.po;

import java.time.LocalDateTime;

/**
 * 訓練記録明細エンティティクラス
 */
public class TrainingRecordItem {
    
    /**
     * 主キーID
     */
    private Long id;
    
    /**
     * 訓練ID
     */
    private Long trainingId;
    
    /**
     * 正解かどうか
     */
    private Boolean ifRight;
    
    /**
     * 現在の番号（第何問目）
     */
    private Integer currentNum;
    
    /**
     * 提出日時
     */
    private LocalDateTime submitTime;

    public TrainingRecordItem() {
    }

    public TrainingRecordItem(Long id, Long trainingId, Boolean ifRight, 
                              Integer currentNum, LocalDateTime submitTime) {
        this.id = id;
        this.trainingId = trainingId;
        this.ifRight = ifRight;
        this.currentNum = currentNum;
        this.submitTime = submitTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTrainingId() {
        return trainingId;
    }

    public void setTrainingId(Long trainingId) {
        this.trainingId = trainingId;
    }

    public Boolean getIfRight() {
        return ifRight;
    }

    public void setIfRight(Boolean ifRight) {
        this.ifRight = ifRight;
    }

    public Integer getCurrentNum() {
        return currentNum;
    }

    public void setCurrentNum(Integer currentNum) {
        this.currentNum = currentNum;
    }

    public LocalDateTime getSubmitTime() {
        return submitTime;
    }

    public void setSubmitTime(LocalDateTime submitTime) {
        this.submitTime = submitTime;
    }

    @Override
    public String toString() {
        return "TrainingRecordItem{" +
                "id=" + id +
                ", trainingId=" + trainingId +
                ", ifRight=" + ifRight +
                ", currentNum=" + currentNum +
                ", submitTime=" + submitTime +
                '}';
    }
}