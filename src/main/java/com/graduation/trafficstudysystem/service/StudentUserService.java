package com.graduation.trafficstudysystem.service;

/**
 * 学生向けサービスインターフェース
 */
public interface StudentUserService {
    
    /**
     * 学生ログイン
     *
     * @param sno 学籍番号
     * @return ログイン成功時は JWT トークンを返す
     */
    String login(String sno);

}