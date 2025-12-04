package com.graduation.trafficstudysystem.domain.po;

import java.time.LocalDateTime;

/**
 * 管理者エンティティクラス
 */
public class AdminUser {
    
    /**
     * 主キーID
     */
    private Long id;
    
    /**
     * ユーザー名
     */
    private String userName;
    
    /**
     * パスワード
     */
    private String password;

    /**
     * 学校ID
     */
    private Long schoolId;

    /**
     * ユーザー種別（0＝開発者／1＝一般管理者）
     */
    private Integer type;
    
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

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Long getSchoolId() {
        return schoolId;
    }

    public void setSchoolId(Long schoolId) {
        this.schoolId = schoolId;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "AdminUser{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", schoolId=" + schoolId +
                ", type=" + type +
                ", createTime=" + createTime +
                '}';
    }
}