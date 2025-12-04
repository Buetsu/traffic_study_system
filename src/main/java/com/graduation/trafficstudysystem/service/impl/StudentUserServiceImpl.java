package com.graduation.trafficstudysystem.service.impl;

import com.graduation.trafficstudysystem.dao.StudentUserDao;
import com.graduation.trafficstudysystem.dao.impl.StudentUserDaoImpl;
import com.graduation.trafficstudysystem.domain.po.StudentUser;
import com.graduation.trafficstudysystem.service.StudentUserService;
import com.graduation.trafficstudysystem.utils.JwtUtil;

/**
 * 学生向けサービスの実装クラス
 */
public class StudentUserServiceImpl implements StudentUserService {
    
    private StudentUserDao studentUserDao = new StudentUserDaoImpl();
    
    @Override
    public String login(String sno) {
        // 1. パラメータチェック
        if (sno == null || sno.trim().isEmpty()) {
            throw new RuntimeException("学籍番号は必須です。");
        }
        
        // 2. 学籍番号から学生情報を取得
        StudentUser studentUser = studentUserDao.findBySno(sno);
        
        // 3. 学生が存在するかを確認
        if (studentUser == null) {
            throw new RuntimeException("学籍番号が存在しません。");
        }
        
        // 4. アカウント状態の確認
        if (studentUser.getStatus() == null || !studentUser.getStatus()) {
            throw new RuntimeException("アカウントは無効化されています。");
        }
        
        // 5. JWTトークンを生成
        return JwtUtil.generateToken(studentUser.getId());
    }

}