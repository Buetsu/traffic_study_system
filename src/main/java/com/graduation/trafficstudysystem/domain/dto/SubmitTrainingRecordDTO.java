package com.graduation.trafficstudysystem.domain.dto;

/**
 * 訓練結果送信DTO
 */
public class SubmitTrainingRecordDTO {
    
    /**
     * 訓練記録ID
     */
    private Long trainingId;
    
    /**
     * 第何問目
     */
    private Integer currentNum;
    
    /**
     * 正解かどうか（true＝正解、false＝不正解）
     */
    private Boolean ifRight;
    
    /**
     * 提出時刻（形式：yyyy-MM-dd HH:mm:ss）
     */
    private String submitTime;

    public SubmitTrainingRecordDTO() {
    }

    public SubmitTrainingRecordDTO(Long trainingId, Integer currentNum, Boolean ifRight, String submitTime) {
        this.trainingId = trainingId;
        this.currentNum = currentNum;
        this.ifRight = ifRight;
        this.submitTime = submitTime;
    }

    public Long getTrainingId() {
        return trainingId;
    }

    public void setTrainingId(Long trainingId) {
        this.trainingId = trainingId;
    }

    public Integer getCurrentNum() {
        return currentNum;
    }

    public void setCurrentNum(Integer currentNum) {
        this.currentNum = currentNum;
    }

    public Boolean getIfRight() {
        return ifRight;
    }

    public void setIfRight(Boolean ifRight) {
        this.ifRight = ifRight;
    }

    public String getSubmitTime() {
        return submitTime;
    }

    public void setSubmitTime(String submitTime) {
        this.submitTime = submitTime;
    }

    @Override
    public String toString() {
        return "SubmitTrainingRecordDTO{" +
                "trainingId=" + trainingId +
                ", currentNum=" + currentNum +
                ", ifRight=" + ifRight +
                ", submitTime='" + submitTime + '\'' +
                '}';
    }
}