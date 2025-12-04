package com.graduation.trafficstudysystem.domain.po;

import java.time.LocalDateTime;

/**
 * 学生エンティティクラス
 */
public class StudentUser {
    
    /**
     * 主キーID
     */
    private Long id;
    
    /**
     * 学籍番号
     */
    private String sno;
    
    /**
     * 姓
     */
    private String firstName;

    /**
     * 名
     */
    private String lastName;
    
    /**
     * 性別（0＝男、1＝女）
     */
    private Boolean gender;

    /** 保護者ID */
    private Long parentId;

    /** 学校ID */
    private Long schoolId;
    
    /**
     * 学年／クラス
     */
    private String className;

    /**
     * ステータス（1＝有効、0＝無効）
     */
    private Boolean status;
    
    /**
     * 作成日時
     */
    private LocalDateTime createTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSno() {
        return sno;
    }

    public void setSno(String sno) {
        this.sno = sno;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Boolean getGender() {
        return gender;
    }

    public void setGender(Boolean gender) {
        this.gender = gender;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Long getSchoolId() {
        return schoolId;
    }

    public void setSchoolId(Long schoolId) {
        this.schoolId = schoolId;
    }

    @Override
    public String toString() {
        return "StudentUser{" +
                "id=" + id +
                ", sno='" + sno + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", gender=" + gender +
                ", parentId=" + parentId +
                ", schoolId=" + schoolId +
                ", className='" + className + '\'' +
                ", status=" + status +
                ", createTime=" + createTime +
                '}';
    }
}