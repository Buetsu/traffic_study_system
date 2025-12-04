package com.graduation.trafficstudysystem.domain.dto;

/**
 * 訓練結果送信レスポンスDTO
 */
public class SubmitResultDTO {
    
    /**
     * 現在の問題番号
     */
    private Integer currentNum;
    
    /**
     * 正解かどうか
     */
    private Boolean ifRight;
    
    /**
     * 進捗（例：3/10）
     */
    private String progress;

    public SubmitResultDTO() {
    }

    public SubmitResultDTO(Integer currentNum, Boolean ifRight, String progress) {
        this.currentNum = currentNum;
        this.ifRight = ifRight;
        this.progress = progress;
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

    public String getProgress() {
        return progress;
    }

    public void setProgress(String progress) {
        this.progress = progress;
    }

    @Override
    public String toString() {
        return "SubmitResultDTO{" +
                "currentNum=" + currentNum +
                ", ifRight=" + ifRight +
                ", progress='" + progress + '\'' +
                '}';
    }
}