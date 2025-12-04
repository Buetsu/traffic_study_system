package com.graduation.trafficstudysystem.domain.vo;

import java.time.LocalDateTime;

/**
 * 訓練記録のビューオブジェクト（学生情報・学校情報を含む）
 */
public class TrainingRecordVO {

    private Long id;
    private Long studentId;
    private String studentSno;
    private String studentFirstName;
    private String studentLastName;
    private String className;
    private Long schoolId;
    private String schoolName;
    private LocalDateTime trainingDate;
    private Integer trainingDuration;
    private Integer itemNum;
    private Integer score;
    private Integer answeredCount;
    private Integer correctCount;
    private Double accuracy;
    private LocalDateTime createTime;

    /**
     * 評価コード（excellent / good / pass / need_improve）
     */
    private String level;

    /**
     * 評価名称（優秀 / 良好 / 合格 / 改善が必要）
     */
    private String levelText;

    /**
     * 診断サマリー（固定文言）
     */
    private String summary;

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

    public String getStudentSno() {
        return studentSno;
    }

    public void setStudentSno(String studentSno) {
        this.studentSno = studentSno;
    }

    public String getStudentFirstName() {
        return studentFirstName;
    }

    public void setStudentFirstName(String studentFirstName) {
        this.studentFirstName = studentFirstName;
    }

    public String getStudentLastName() {
        return studentLastName;
    }

    public void setStudentLastName(String studentLastName) {
        this.studentLastName = studentLastName;
    }

    public String getStudentName() {
        StringBuilder builder = new StringBuilder();
        if (studentFirstName != null) {
            builder.append(studentFirstName);
        }
        if (studentLastName != null) {
            builder.append(studentLastName);
        }
        return builder.toString();
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Long getSchoolId() {
        return schoolId;
    }

    public void setSchoolId(Long schoolId) {
        this.schoolId = schoolId;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public LocalDateTime getTrainingDate() {
        return trainingDate;
    }

    public void setTrainingDate(LocalDateTime trainingDate) {
        this.trainingDate = trainingDate;
    }

    public Integer getTrainingDuration() {
        return trainingDuration;
    }

    public void setTrainingDuration(Integer trainingDuration) {
        this.trainingDuration = trainingDuration;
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

    public Integer getAnsweredCount() {
        return answeredCount;
    }

    public void setAnsweredCount(Integer answeredCount) {
        this.answeredCount = answeredCount;
    }

    public Integer getCorrectCount() {
        return correctCount;
    }

    public void setCorrectCount(Integer correctCount) {
        this.correctCount = correctCount;
    }

    public Double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(Double accuracy) {
        this.accuracy = accuracy;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getLevelText() {
        return levelText;
    }

    public void setLevelText(String levelText) {
        this.levelText = levelText;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}