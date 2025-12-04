package com.graduation.trafficstudysystem.service;

import java.util.List;

import com.graduation.trafficstudysystem.domain.po.AdminUser;
import com.graduation.trafficstudysystem.domain.vo.AdminUserVO;

/**
 * 管理者サービスインターフェース
 */
public interface AdminUserService {
    
    /**
     * 管理者ログイン
     *
     * @param userName ユーザー名
     * @param password パスワード
     * @param type ユーザー種別：0=開発者、1=学校管理者
     * @return ログイン成功時は管理者情報を返す
     * @throws IllegalArgumentException ユーザー名またはパスワードが不正な場合
     */
    AdminUser login(String userName, String password, Integer type);
    
    /**
     * IDによる管理者情報の取得
     *
     * @param id 管理者ID
     * @return 管理者情報（存在しない場合は null）
     */
    AdminUser getById(Long id);
    
    /**
     * ユーザー名による管理者情報の取得
     *
     * @param userName ユーザー名
     * @return 管理者情報（存在しない場合は null）
     */
    AdminUser getByUserName(String userName);

    /**
     * 管理者一覧の取得（学校情報付き）
     *
     * @param keyword ユーザー名の検索キーワード
     * @return 管理者ビューオブジェクトのリスト
     */
    List<AdminUserVO> listWithSchool(String keyword);

    /**
     * 管理者の新規作成
     *
     * @param adminUser 管理者情報
     */
    void create(AdminUser adminUser);

    /**
     * 管理者情報の更新
     *
     * @param adminUser 管理者情報
     */
    void update(AdminUser adminUser);

    /**
     * 管理者の削除
     *
     * @param id 管理者ID
     */
    void delete(Long id);
}