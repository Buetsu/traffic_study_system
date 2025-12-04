package com.graduation.trafficstudysystem.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.graduation.trafficstudysystem.dao.SchoolDao;
import com.graduation.trafficstudysystem.domain.po.School;
import com.graduation.trafficstudysystem.utils.DbUtil;

/**
 * 学校データアクセス実装クラス
 */
public class SchoolDaoImpl implements SchoolDao {

    @Override
    public List<School> findAll() {
        return queryList("SELECT id, school_name, description, school_code, create_time FROM school ORDER BY create_time DESC", null);
    }

    @Override
    public List<School> search(String keyword) {
        return queryList("SELECT id, school_name, description, school_code, create_time FROM school WHERE school_name LIKE ? OR school_code LIKE ? ORDER BY create_time DESC",
                ps -> {
                    String like = "%" + keyword + "%";
                    ps.setString(1, like);
                    ps.setString(2, like);
                });
    }

    @Override
    public School findById(Long id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        School school = null;

        try {
            conn = DbUtil.getConnection();
            String sql = "SELECT id, school_name, description, school_code, create_time FROM school WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                school = buildSchool(rs);
            }
        } catch (Exception e) {
            throw new RuntimeException("查询学校失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }

        return school;
    }

    @Override
    public School findByCode(String schoolCode) {
        if (schoolCode == null || schoolCode.trim().isEmpty()) {
            return null;
        }
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        School school = null;
        try {
            conn = DbUtil.getConnection();
            String sql = "SELECT id, school_name, description, school_code, create_time FROM school WHERE school_code = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, schoolCode);
            rs = ps.executeQuery();
            if (rs.next()) {
                school = buildSchool(rs);
            }
        } catch (Exception e) {
            throw new RuntimeException("根据编码查询学校失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }
        return school;
    }

    @Override
    public int insert(School school) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DbUtil.getConnection();
            String sql = "INSERT INTO school (school_name, description, school_code, create_time) VALUES (?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, school.getSchoolName());
            ps.setString(2, school.getDescription());
            ps.setString(3, school.getSchoolCode());
            ps.setTimestamp(4, Timestamp.valueOf(school.getCreateTime()));
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("新增学校失败", e);
        } finally {
            DbUtil.close(conn, ps, null);
        }
    }

    @Override
    public int update(School school) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DbUtil.getConnection();
            String sql = "UPDATE school SET school_name = ?, description = ?, school_code = ? WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, school.getSchoolName());
            ps.setString(2, school.getDescription());
            ps.setString(3, school.getSchoolCode());
            ps.setLong(4, school.getId());
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("更新学校失败", e);
        } finally {
            DbUtil.close(conn, ps, null);
        }
    }

    @Override
    public int delete(Long id) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DbUtil.getConnection();
            String sql = "DELETE FROM school WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("删除学校失败", e);
        } finally {
            DbUtil.close(conn, ps, null);
        }
    }

    private List<School> queryList(String sql, StatementSetter setter) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<School> schools = new ArrayList<>();
        try {
            conn = DbUtil.getConnection();
            ps = conn.prepareStatement(sql);
            if (setter != null) {
                setter.accept(ps);
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                schools.add(buildSchool(rs));
            }
        } catch (Exception e) {
            throw new RuntimeException("查询学校列表失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }
        return schools;
    }

    @FunctionalInterface
    private interface StatementSetter {
        void accept(PreparedStatement ps) throws Exception;
    }

    private School buildSchool(ResultSet rs) throws Exception {
        School school = new School();
        school.setId(rs.getLong("id"));
        school.setSchoolName(rs.getString("school_name"));
        school.setDescription(rs.getString("description"));
        school.setSchoolCode(rs.getString("school_code"));
        Timestamp createTime = rs.getTimestamp("create_time");
        if (createTime != null) {
            school.setCreateTime(createTime.toLocalDateTime());
        }
        return school;
    }
}


