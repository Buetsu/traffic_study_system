package com.graduation.trafficstudysystem.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import com.graduation.trafficstudysystem.dao.ParentDao;
import com.graduation.trafficstudysystem.dao.impl.ParentDaoImpl;
import com.graduation.trafficstudysystem.domain.po.Parent;
import com.graduation.trafficstudysystem.service.ParentService;

/**
 * 保護者情報サービスの実装クラス
 */
public class ParentServiceImpl implements ParentService {

    private final ParentDao parentDao = new ParentDaoImpl();

    @Override
    public List<Parent> list(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return parentDao.findAll();
        }
        return parentDao.search(keyword.trim());
    }

    @Override
    public Parent getById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("保護者IDは必須です。");
        }
        Parent parent = parentDao.findById(id);
        if (parent == null) {
            throw new IllegalArgumentException("指定された保護者は存在しません。");
        }
        return parent;
    }

    @Override
    public void create(Parent parent) {
        if (parent == null) {
            throw new IllegalArgumentException("保護者情報は必須です。");
        }
        validateNames(parent.getFirstName(), parent.getLastName());
        if (parent.getCreateTime() == null) {
            parent.setCreateTime(LocalDateTime.now());
        }
        parentDao.insert(parent);
    }

    @Override
    public void update(Parent parent) {
        if (parent == null || parent.getId() == null) {
            throw new IllegalArgumentException("保護者IDは必須です。");
        }
        validateNames(parent.getFirstName(), parent.getLastName());
        parentDao.update(parent);
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("保護者IDは必須です。");
        }
        parentDao.delete(id);
    }

    @Override
    public Parent login(String firstName, String lastName) {
        validateNames(firstName, lastName);
        Parent parent = parentDao.findByName(firstName.trim(), lastName.trim());
        if (parent == null) {
            throw new IllegalArgumentException("保護者名が正しくない、または未登録です。");
        }
        return parent;
    }

    private void validateNames(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("姓は必須です。");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("名は必須です。");
        }
    }
}