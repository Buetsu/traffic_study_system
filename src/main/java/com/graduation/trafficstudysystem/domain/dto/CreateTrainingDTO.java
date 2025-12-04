package com.graduation.trafficstudysystem.domain.dto;

/**
 * 訓練記録作成DTO
 */
public class CreateTrainingDTO {
    
    /**
     * 学生ID
     */
    private Long studentId;
    
    /**
     * 訓練問題数
     */
    private Integer itemNum;
    
    /**
     * 訓練日（形式：yyyy-MM-dd）
     */
    private String trainingDate;
    
    /**
     * 訓練時間（単位：秒）
     */
    private Integer trainingDuration;

    public CreateTrainingDTO() {
    }

    public CreateTrainingDTO(Long studentId, Integer itemNum, String trainingDate, Integer trainingDuration) {
        this.studentId = studentId;
        this.itemNum = itemNum;
        this.trainingDate = trainingDate;
        this.trainingDuration = trainingDuration;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Integer getItemNum() {
        return itemNum;
    }

    public void setItemNum(Integer itemNum) {
        this.itemNum = itemNum;
    }

    public String getTrainingDate() {
        return trainingDate;
    }

    public void setTrainingDate(String trainingDate) {
        this.trainingDate = trainingDate;
    }

    public Integer getTrainingDuration() {
        return trainingDuration;
    }

    public void setTrainingDuration(Integer trainingDuration) {
        this.trainingDuration = trainingDuration;
    }

    @Override
    public String toString() {
        return "CreateTrainingDTO{" +
                "studentId=" + studentId +
                ", itemNum=" + itemNum +
                ", trainingDate='" + trainingDate + '\'' +
                ", trainingDuration=" + trainingDuration +
                '}';
    }
}