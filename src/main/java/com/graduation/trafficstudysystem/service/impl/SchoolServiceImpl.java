package com.graduation.trafficstudysystem.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import com.graduation.trafficstudysystem.dao.SchoolDao;
import com.graduation.trafficstudysystem.dao.impl.SchoolDaoImpl;
import com.graduation.trafficstudysystem.domain.po.School;
import com.graduation.trafficstudysystem.service.SchoolService;

/**
 * 学校情報サービスの実装クラス
 */
public class SchoolServiceImpl implements SchoolService {

    private final SchoolDao schoolDao = new SchoolDaoImpl();

    @Override
    public List<School> list(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return schoolDao.findAll();
        }
        return schoolDao.search(keyword.trim());
    }

    @Override
    public School getById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("学校IDは必須です。");
        }
        return schoolDao.findById(id);
    }

    @Override
    public void create(School school) {
        validateSchoolForCreate(school);
        school.setCreateTime(LocalDateTime.now());
        schoolDao.insert(school);
    }

    @Override
    public void update(School school) {
        if (school == null || school.getId() == null) {
            throw new IllegalArgumentException("学校IDは必須です。");
        }
        validateSchoolBasic(school);
        School exist = schoolDao.findById(school.getId());
        if (exist == null) {
            throw new IllegalArgumentException("指定された学校は存在しません。");
        }
        if (isNonBlank(school.getSchoolCode())) {
            School other = schoolDao.findByCode(school.getSchoolCode());
            if (other != null && !other.getId().equals(school.getId())) {
                throw new IllegalArgumentException("この学校コードは既に使用されています。");
            }
        }
        schoolDao.update(school);
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("学校IDは必須です。");
        }
        schoolDao.delete(id);
    }

    private void validateSchoolForCreate(School school) {
        validateSchoolBasic(school);
        if (isNonBlank(school.getSchoolCode())) {
            School existCode = schoolDao.findByCode(school.getSchoolCode());
            if (existCode != null) {
                throw new IllegalArgumentException("この学校コードは既に使用されています。");
            }
        }
    }

    private void validateSchoolBasic(School school) {
        if (school == null) {
            throw new IllegalArgumentException("学校情報は必須です。");
        }
        if (!isNonBlank(school.getSchoolName())) {
            throw new IllegalArgumentException("学校名は必須です。");
        }
        trimFields(school);
    }

    private void trimFields(School school) {
        if (school.getSchoolName() != null) {
            school.setSchoolName(school.getSchoolName().trim());
        }
        if (school.getSchoolCode() != null) {
            String code = school.getSchoolCode().trim();
            school.setSchoolCode(code.isEmpty() ? null : code);
        }
        if (school.getDescription() != null) {
            school.setDescription(school.getDescription().trim());
        }
    }

    private boolean isNonBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }
}