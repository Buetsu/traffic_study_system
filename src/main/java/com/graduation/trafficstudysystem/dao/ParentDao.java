package com.graduation.trafficstudysystem.dao;

import java.util.List;

import com.graduation.trafficstudysystem.domain.po.Parent;

/**
 * 保護者データアクセスインターフェース
 */
public interface ParentDao {

    /**
     * 全保護者を検索
     */
    List<Parent> findAll();

    /**
     * キーワード検索（姓・名）
     */
    List<Parent> search(String keyword);

    /**
     * IDで検索
     */
    Parent findById(Long id);

    /**
     * 姓＋名で完全一致検索
     */
    Parent findByName(String firstName, String lastName);

    /**
     * 保護者を新規追加
     */
    int insert(Parent parent);

    /**
     * 保護者情報を更新
     */
    int update(Parent parent);

    /**
     * 保護者を削除
     */
    int delete(Long id);
}