package com.graduation.trafficstudysystem.dao;

import java.util.List;

import com.graduation.trafficstudysystem.domain.po.School;

/**
 * 学校データアクセスインターフェース
 */
public interface SchoolDao {

    /**
     * 全ての学校を検索
     * @return 学校リスト
     */
    List<School> findAll();

    /**
     * キーワードで学校を検索
     * @param keyword 名称またはコードのキーワード
     * @return 学校リスト
     */
    List<School> search(String keyword);

    /**
     * IDで学校を検索
     * @param id 学校ID
     * @return 学校情報、存在しない場合はnull
     */
    School findById(Long id);

    /**
     * 学校コードで検索
     * @param schoolCode 学校コード
     * @return 学校情報
     */
    School findByCode(String schoolCode);

    /**
     * 学校を新規追加
     * @param school 学校情報
     * @return 影響行数
     */
    int insert(School school);

    /**
     * 学校情報を更新
     * @param school 学校情報
     * @return 影響行数
     */
    int update(School school);

    /**
     * 学校を削除
     * @param id 学校ID
     * @return 影響行数
     */
    int delete(Long id);
}