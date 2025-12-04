package com.graduation.trafficstudysystem.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import com.graduation.trafficstudysystem.dao.ParentDao;
import com.graduation.trafficstudysystem.dao.SchoolDao;
import com.graduation.trafficstudysystem.dao.StudentUserDao;
import com.graduation.trafficstudysystem.dao.impl.ParentDaoImpl;
import com.graduation.trafficstudysystem.dao.impl.SchoolDaoImpl;
import com.graduation.trafficstudysystem.dao.impl.StudentUserDaoImpl;
import com.graduation.trafficstudysystem.domain.po.Parent;
import com.graduation.trafficstudysystem.domain.po.School;
import com.graduation.trafficstudysystem.domain.po.StudentUser;
import com.graduation.trafficstudysystem.domain.vo.StudentVO;
import com.graduation.trafficstudysystem.service.StudentManageService;

/**
 * 学生管理（管理画面）サービスの実装クラス
 */
public class StudentManageServiceImpl implements StudentManageService {

    private final StudentUserDao studentUserDao = new StudentUserDaoImpl();
    private final SchoolDao schoolDao = new SchoolDaoImpl();
    private final ParentDao parentDao = new ParentDaoImpl();

    @Override
    public List<StudentVO> list(String keyword) {
        return studentUserDao.listWithRelation(keyword);
    }

    @Override
    public StudentVO getDetail(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("学生IDは必須です。");
        }
        StudentVO vo = studentUserDao.findVoById(id);
        if (vo == null) {
            throw new IllegalArgumentException("指定された学生は存在しません。");
        }
        return vo;
    }

    @Override
    public void create(StudentUser studentUser) {
        validateStudent(studentUser, false);
        studentUser.setCreateTime(LocalDateTime.now());
        if (studentUser.getStatus() == null) {
            studentUser.setStatus(Boolean.TRUE);
        }
        studentUserDao.insert(studentUser);
    }

    @Override
    public void update(StudentUser studentUser) {
        if (studentUser == null || studentUser.getId() == null) {
            throw new IllegalArgumentException("学生IDは必須です。");
        }
        validateStudent(studentUser, true);
        studentUserDao.update(studentUser);
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("学生IDは必須です。");
        }
        studentUserDao.delete(id);
    }

    private void validateStudent(StudentUser studentUser, boolean isUpdate) {
        if (studentUser == null) {
            throw new IllegalArgumentException("学生情報は必須です。");
        }
        requireText(studentUser.getSno(), "学籍番号は必須です。");
        requireText(studentUser.getFirstName(), "姓は必須です。");
        requireText(studentUser.getLastName(), "名は必須です。");
        requireText(studentUser.getClassName(), "クラスは必須です。");

        if (studentUser.getGender() == null) {
            throw new IllegalArgumentException("性別を選択してください。");
        }

        if (studentUser.getStatus() == null) {
            studentUser.setStatus(Boolean.TRUE);
        }

        if (studentUser.getSchoolId() != null) {
            School school = schoolDao.findById(studentUser.getSchoolId());
            if (school == null) {
                throw new IllegalArgumentException("学校が存在しません。");
            }
        }

        if (studentUser.getParentId() != null) {
            Parent parent = parentDao.findById(studentUser.getParentId());
            if (parent == null) {
                throw new IllegalArgumentException("保護者が存在しません。");
            }
        }
    }

    private void requireText(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
    }
}