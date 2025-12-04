package com.graduation.trafficstudysystem.service;

import java.util.List;

import com.graduation.trafficstudysystem.domain.po.Parent;

/**
 * 保護者情報サービスインターフェース
 */
public interface ParentService {

    /**
     * 保護者一覧の取得
     *
     * @param keyword 氏名の検索キーワード
     * @return 保護者リスト
     */
    List<Parent> list(String keyword);

    /**
     * IDによる保護者情報の取得
     *
     * @param id 保護者ID
     * @return 保護者情報
     */
    Parent getById(Long id);

    /**
     * 保護者情報の新規登録
     *
     * @param parent 保護者情報
     */
    void create(Parent parent);

    /**
     * 保護者情報の更新
     *
     * @param parent 保護者情報
     */
    void update(Parent parent);

    /**
     * 保護者の削除
     *
     * @param id 保護者ID
     */
    void delete(Long id);

    /**
     * 保護者ログイン（氏名による認証）
     *
     * @param firstName 姓
     * @param lastName 名
     * @return 認証成功時の保護者情報
     */
    Parent login(String firstName, String lastName);
}