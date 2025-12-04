package com.graduation.trafficstudysystem.dao;

import java.util.List;

import com.graduation.trafficstudysystem.domain.po.AdminUser;
/**
 * 管理者データアクセスインターフェース
 */
import com.graduation.trafficstudysystem.domain.vo.AdminUserVO;

public interface AdminUserDao {
    
    /**
     * ユーザー名で管理者情報を検索
     * @param userName ユーザー名
     * @return 管理者情報、存在しない場合はnull
     */
    AdminUser findByUserName(String userName);
    
    /**
     * IDで管理者情報を検索
     * @param id 管理者ID
     * @return 管理者情報、存在しない場合はnull
     */
    AdminUser findById(Long id);
    
    /**
     * 管理者を新規追加
     * @param adminUser 管理者情報
     * @return 影響行数
     */
    int insert(AdminUser adminUser);
    
    /**
     * 管理者情報を更新
     * @param adminUser 管理者情報
     * @return 影響行数
     */
    int update(AdminUser adminUser);
    
    /**
     * 管理者を削除
     * @param id 管理者ID
     * @return 影響行数
     */
    int delete(Long id);

    /**
     * 学校名付きで管理者一覧を取得
     * @param keyword ユーザー名のキーワード、空可
     * @return 管理者一覧
     */
    List<AdminUserVO> listWithSchool(String keyword);
}