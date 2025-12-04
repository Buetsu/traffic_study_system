package com.graduation.trafficstudysystem.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import com.graduation.trafficstudysystem.dao.AdminUserDao;
import com.graduation.trafficstudysystem.dao.impl.AdminUserDaoImpl;
import com.graduation.trafficstudysystem.domain.po.AdminUser;
import com.graduation.trafficstudysystem.domain.vo.AdminUserVO;
import com.graduation.trafficstudysystem.service.AdminUserService;

/**
 * 管理者サービスの実装クラス
 */
public class AdminUserServiceImpl implements AdminUserService {
    
    private final AdminUserDao adminUserDao = new AdminUserDaoImpl();
    
    @Override
    public AdminUser login(String userName, String password, Integer type) {
        // 1. パラメータチェック
        if (userName == null || userName.trim().isEmpty()) {
            throw new IllegalArgumentException("ユーザー名は必須です。");
        }
        
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("パスワードは必須です。");
        }

        if (type == null) {
            throw new IllegalArgumentException("ユーザー種別は必須です。");
        }
        
        // 2. ユーザー名で管理者を検索
        AdminUser adminUser = adminUserDao.findByUserName(userName);
        
        if (adminUser == null) {
            throw new IllegalArgumentException("ユーザー名またはパスワードが正しくありません。");
        }
        
        // 3. パスワードを検証
        if (!password.equals(adminUser.getPassword())) {
            throw new IllegalArgumentException("ユーザー名またはパスワードが正しくありません。");
        }

        if (adminUser.getType() == null) {
            adminUser.setType(1);
        }
        if (!type.equals(adminUser.getType())) {
            throw new IllegalArgumentException("ユーザー種別が正しくありません。");
        }
        
        // 4. パスワードを除いた管理者情報を返却
        adminUser.setPassword(null);
        return adminUser;
    }
    
    @Override
    public AdminUser getById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("管理者IDは必須です。");
        }
        return adminUserDao.findById(id);
    }
    
    @Override
    public AdminUser getByUserName(String userName) {
        if (userName == null || userName.trim().isEmpty()) {
            throw new IllegalArgumentException("ユーザー名は必須です。");
        }
        return adminUserDao.findByUserName(userName);
    }

    @Override
    public List<AdminUserVO> listWithSchool(String keyword) {
        return adminUserDao.listWithSchool(keyword);
    }

    @Override
    public void create(AdminUser adminUser) {
        if (adminUser == null) {
            throw new IllegalArgumentException("管理者情報は必須です。");
        }
        validateRequired(adminUser.getUserName(), "ユーザー名は必須です。");
        validateRequired(adminUser.getPassword(), "パスワードは必須です。");

        AdminUser exist = adminUserDao.findByUserName(adminUser.getUserName());
        if (exist != null) {
            throw new IllegalArgumentException("このユーザー名は既に使用されています。");
        }

        adminUser.setCreateTime(LocalDateTime.now());
        if (adminUser.getType() == null) {
            adminUser.setType(1);
        }
        adminUserDao.insert(adminUser);
    }

    @Override
    public void update(AdminUser adminUser) {
        if (adminUser == null || adminUser.getId() == null) {
            throw new IllegalArgumentException("管理者IDは必須です。");
        }
        validateRequired(adminUser.getUserName(), "ユーザー名は必須です。");

        AdminUser exist = adminUserDao.findById(adminUser.getId());
        if (exist == null) {
            throw new IllegalArgumentException("指定された管理者は存在しません。");
        }

        AdminUser other = adminUserDao.findByUserName(adminUser.getUserName());
        if (other != null && !other.getId().equals(adminUser.getId())) {
            throw new IllegalArgumentException("このユーザー名は既に使用されています。");
        }

        if (adminUser.getPassword() == null || adminUser.getPassword().trim().isEmpty()) {
            adminUser.setPassword(exist.getPassword());
        }
        if (adminUser.getType() == null) {
            adminUser.setType(exist.getType());
        }
        adminUserDao.update(adminUser);
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("管理者IDは必須です。");
        }
        adminUserDao.delete(id);
    }

    private void validateRequired(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
    }
}