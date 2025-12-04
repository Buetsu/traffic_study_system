package com.graduation.trafficstudysystem.service;

import java.util.List;

import com.graduation.trafficstudysystem.domain.po.StudentUser;
import com.graduation.trafficstudysystem.domain.vo.StudentVO;

/**
 * 学生管理（管理画面）サービスインターフェース
 */
public interface StudentManageService {

    /**
     * 学生一覧の取得
     *
     * @param keyword 検索キーワード（氏名・学籍番号など）
     * @return 学生ビューオブジェクトのリスト
     */
    List<StudentVO> list(String keyword);

    /**
     * 学生詳細の取得（学校・保護者などの関連情報を含む）
     *
     * @param id 学生ID
     * @return 学生詳細情報
     */
    StudentVO getDetail(Long id);

    /**
     * 学生情報の新規登録
     *
     * @param studentUser 学生情報
     */
    void create(StudentUser studentUser);

    /**
     * 学生情報の更新
     *
     * @param studentUser 学生情報
     */
    void update(StudentUser studentUser);

    /**
     * 学生の削除
     *
     * @param id 学生ID
     */
    void delete(Long id);
}