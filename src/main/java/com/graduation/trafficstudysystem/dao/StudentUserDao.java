package com.graduation.trafficstudysystem.dao;

import java.util.List;

import com.graduation.trafficstudysystem.domain.po.StudentUser;
import com.graduation.trafficstudysystem.domain.vo.StudentVO;

/**
 * 学生データアクセスインターフェース
 */
public interface StudentUserDao {
    
    /**
     * 学籍番号で学生情報を取得
     * @param sno 学籍番号
     * @return 学生情報、存在しない場合は null
     */
    StudentUser findBySno(String sno);

    /**
     * IDで学生情報を取得
     * @param id 学生ID
     * @return 学生情報、存在しない場合は null
     */
    StudentUser findById(Long id);
    
    /**
     * 学生を新規追加
     * @param studentUser 学生情報
     * @return 影響行数
     */
    int insert(StudentUser studentUser);

    /**
     * 学生情報を更新
     * @param studentUser 学生情報
     * @return 影響行数
     */
    int update(StudentUser studentUser);

    /**
     * 学生を削除
     * @param id 学生ID
     * @return 影響行数
     */
    int delete(Long id);

    /**
     * 学校および保護者情報を含む学生一覧を取得
     * @param keyword 検索キーワード
     * @return 学生ビューリスト
     */
    List<StudentVO> listWithRelation(String keyword);

    /**
     * 単一学生のビューオブジェクトを取得
     * @param id 学生ID
     * @return ビューオブジェクト
     */
    StudentVO findVoById(Long id);

}