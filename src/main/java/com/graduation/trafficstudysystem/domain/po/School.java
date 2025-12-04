package com.graduation.trafficstudysystem.domain.po;

import java.time.LocalDateTime;

/**
 * 学校エンティティ
 */
public class School {

    private Long id;

    /** 学校名 */
    private String schoolName;

    /** 説明（備考） */
    private String description;

    /** 学校コード */
    private String schoolCode;

    /** 作成日時 */
    private LocalDateTime createTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSchoolCode() {
        return schoolCode;
    }

    public void setSchoolCode(String schoolCode) {
        this.schoolCode = schoolCode;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "School{" +
                "id=" + id +
                ", schoolName='" + schoolName + '\'' +
                ", description='" + description + '\'' +
                ", schoolCode='" + schoolCode + '\'' +
                ", createTime=" + createTime +
                '}';
    }
}