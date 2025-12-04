package com.graduation.trafficstudysystem.service;

import java.util.List;

import com.graduation.trafficstudysystem.domain.po.School;

/**
 * 学校情報サービスインターフェース
 */
public interface SchoolService {

    /**
     * 学校一覧の取得
     *
     * @param keyword 検索キーワード（任意）
     * @return 学校リスト
     */
    List<School> list(String keyword);

    /**
     * 学校詳細の取得
     *
     * @param id 学校ID
     * @return 学校情報
     */
    School getById(Long id);

    /**
     * 学校情報の新規登録
     *
     * @param school 学校情報
     */
    void create(School school);

    /**
     * 学校情報の更新
     *
     * @param school 学校情報
     */
    void update(School school);

    /**
     * 学校の削除
     *
     * @param id 学校ID
     */
    void delete(Long id);
}