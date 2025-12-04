package com.graduation.trafficstudysystem.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.graduation.trafficstudysystem.dao.StudentUserDao;
import com.graduation.trafficstudysystem.domain.po.StudentUser;
import com.graduation.trafficstudysystem.domain.vo.StudentVO;
import com.graduation.trafficstudysystem.utils.DbUtil;

/**
 * 学校データアクセス実装クラス
 */
public class StudentUserDaoImpl implements StudentUserDao {
    
    @Override
    public StudentUser findBySno(String sno) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        StudentUser studentUser = null;
        
        try {
            conn = DbUtil.getConnection();
            String sql = "SELECT id, sno, first_name, last_name, gender, class_name, parent_id, school_id, status, create_time " +
                        "FROM student_user WHERE sno = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, sno);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                studentUser = new StudentUser();
                studentUser.setId(rs.getLong(1));
                studentUser.setSno(rs.getString(2));
                studentUser.setFirstName(rs.getString(3));
                studentUser.setLastName(rs.getString(4));
                studentUser.setGender(rs.getBoolean(5));
                studentUser.setClassName(rs.getString(6));
                studentUser.setParentId(rs.getLong(7));
                studentUser.setSchoolId(rs.getLong(8));
                studentUser.setStatus(rs.getBoolean(9));
                Timestamp createTime = rs.getTimestamp(10);
                if (createTime != null) {
                    studentUser.setCreateTime(createTime.toLocalDateTime());
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("查询学生信息失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }
        
        return studentUser;
    }
    
    @Override
    public StudentUser findById(Long id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        StudentUser studentUser = null;
        
        try {
            conn = DbUtil.getConnection();
            String sql = "SELECT id, sno, first_name, last_name, gender, class_name, parent_id, school_id, status, create_time " +
                        "FROM student_user WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                studentUser = new StudentUser();
                studentUser.setId(rs.getLong(1));
                studentUser.setSno(rs.getString(2));
                studentUser.setFirstName(rs.getString(3));
                studentUser.setLastName(rs.getString(4));
                studentUser.setGender(rs.getBoolean(5));
                studentUser.setClassName(rs.getString(6));
                studentUser.setParentId(rs.getLong(7));
                studentUser.setSchoolId(rs.getLong(8));
                studentUser.setStatus(rs.getBoolean(9));
                Timestamp createTime = rs.getTimestamp(10);
                if (createTime != null) {
                    studentUser.setCreateTime(createTime.toLocalDateTime());
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("查询学生信息失败", e);
        } finally {
            DbUtil.close(conn, ps, rs);
        }
        
        return studentUser;
    }
    
    @Override
    public int insert(StudentUser studentUser) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = DbUtil.getConnection();
            String sql = "INSERT INTO student_user(sno, first_name, last_name, gender, class_name, parent_id, school_Id, " +
                    "status, create_time) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, studentUser.getSno());
            ps.setString(2, studentUser.getFirstName());
            ps.setString(3, studentUser.getLastName());
            ps.setBoolean(4, studentUser.getGender());
            ps.setString(5, studentUser.getClassName());
            if (studentUser.getParentId() != null) {
            ps.setLong(6, studentUser.getParentId());
            } else {
                ps.setNull(6, Types.BIGINT);
            }
            if (studentUser.getSchoolId() != null) {
            ps.setLong(7, studentUser.getSchoolId());
            } else {
                ps.setNull(7, Types.BIGINT);
            }
            ps.setBoolean(8, studentUser.getStatus());
            if (studentUser.getCreateTime() != null) {
                ps.setTimestamp(9, Timestamp.valueOf(studentUser.getCreateTime()));
            } else {
                ps.setTimestamp(9, null);
            }
            
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("新增学生信息失败", e);
        } finally {
            DbUtil.close(conn, ps);
        }
    }
    
    @Override
    public int update(StudentUser studentUser) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = DbUtil.getConnection();
            String sql = "UPDATE student_user SET sno=?, first_name=?, last_name=?, gender=?, class_name=?, " +
                        "parent_id=?, school_id=?, status=? WHERE id=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, studentUser.getSno());
            ps.setString(2, studentUser.getFirstName());
            ps.setString(3, studentUser.getLastName());
            ps.setBoolean(4, studentUser.getGender());
            ps.setString(5, studentUser.getClassName());
            if (studentUser.getParentId() != null) {
            ps.setLong(6, studentUser.getParentId());
            } else {
                ps.setNull(6, Types.BIGINT);
            }
            if (studentUser.getSchoolId() != null) {
            ps.setLong(7, studentUser.getSchoolId());
            } else {
                ps.setNull(7, Types.BIGINT);
            }
            ps.setBoolean(8, studentUser.getStatus());
            ps.setLong(9, studentUser.getId());
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("更新学生信息失败", e);
        } finally {
            DbUtil.close(conn, ps);
        }
    }
    
    @Override
    public int delete(Long id) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = DbUtil.getConnection();
            String sql = "DELETE FROM student_user WHERE id=?";
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            
            return ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("删除学生信息失败", e);
        } finally {
            DbUtil.close(conn, ps);
        }
    }

    @Override
    public List<StudentVO> listWithRelation(String keyword) {
        String baseSql = "SELECT s.id, s.sno, s.first_name, s.last_name, s.gender, s.class_name, s.status, s.school_id, " +
                "sch.school_name, s.parent_id, p.first_name AS parent_first_name, p.last_name AS parent_last_name, s.create_time, " +
                "COUNT(tr.id) AS training_count, AVG(tr.score) AS avg_score " +
                "FROM student_user s " +
                "LEFT JOIN school sch ON s.school_id = sch.id " +
                "LEFT JOIN parent p ON s.parent_id = p.id " +
                "LEFT JOIN training_record tr ON tr.student_id = s.id ";
        StringBuilder sql = new StringBuilder(baseSql);
        String trimmedKeyword = keyword == null ? null : keyword.trim();
        boolean hasKeyword = trimmedKeyword != null && !trimmedKeyword.isEmpty();
        if (hasKeyword) {
            sql.append("WHERE s.sno LIKE ? OR s.first_name LIKE ? OR s.last_name LIKE ? OR sch.school_name LIKE ? ");
        }
        sql.append("GROUP BY s.id, s.sno, s.first_name, s.last_name, s.gender, s.class_name, s.status, s.school_id, sch.school_name, ");
        sql.append("s.parent_id, p.first_name, p.last_name, s.create_time ");
        sql.append("ORDER BY s.create_time DESC");

        List<StudentVO> result = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            if (hasKeyword) {
                String like = "%" + trimmedKeyword + "%";
                ps.setString(1, like);
                ps.setString(2, like);
                ps.setString(3, like);
                ps.setString(4, like);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(buildStudentVO(rs));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("查询学生列表失败", e);
        }
        return result;
    }

    @Override
    public StudentVO findVoById(Long id) {
        String sql = "SELECT s.id, s.sno, s.first_name, s.last_name, s.gender, s.class_name, s.status, s.school_id, " +
                "sch.school_name, s.parent_id, p.first_name AS parent_first_name, p.last_name AS parent_last_name, s.create_time, " +
                "COUNT(tr.id) AS training_count, AVG(tr.score) AS avg_score " +
                "FROM student_user s " +
                "LEFT JOIN school sch ON s.school_id = sch.id " +
                "LEFT JOIN parent p ON s.parent_id = p.id " +
                "LEFT JOIN training_record tr ON tr.student_id = s.id " +
                "WHERE s.id = ? " +
                "GROUP BY s.id, s.sno, s.first_name, s.last_name, s.gender, s.class_name, s.status, s.school_id, sch.school_name, " +
                "s.parent_id, p.first_name, p.last_name, s.create_time";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return buildStudentVO(rs);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("查询学生信息失败", e);
        }
        return null;
    }

    private StudentVO buildStudentVO(ResultSet rs) throws Exception {
        StudentVO vo = new StudentVO();
        vo.setId(rs.getLong("id"));
        vo.setSno(rs.getString("sno"));
        vo.setFirstName(rs.getString("first_name"));
        vo.setLastName(rs.getString("last_name"));
        Object genderObj = rs.getObject("gender");
        if (genderObj != null) {
            vo.setGender(rs.getBoolean("gender"));
        }
        vo.setClassName(rs.getString("class_name"));
        Object statusObj = rs.getObject("status");
        if (statusObj != null) {
            vo.setStatus(rs.getBoolean("status"));
        }
        vo.setSchoolId((Long) rs.getObject("school_id"));
        vo.setSchoolName(rs.getString("school_name"));
        vo.setParentId((Long) rs.getObject("parent_id"));
        String parentFirst = rs.getString("parent_first_name");
        String parentLast = rs.getString("parent_last_name");
        if (parentFirst != null || parentLast != null) {
            StringBuilder nameBuilder = new StringBuilder();
            if (parentFirst != null) {
                nameBuilder.append(parentFirst);
            }
            if (parentLast != null) {
                nameBuilder.append(parentLast);
            }
            vo.setParentName(nameBuilder.toString());
        }
        int trainingCount = rs.getInt("training_count");
        vo.setTrainingCount(rs.wasNull() ? 0 : trainingCount);
        double avgScore = rs.getDouble("avg_score");
        if (!rs.wasNull()) {
            vo.setAvgScore(avgScore);
        }
        Timestamp createTime = rs.getTimestamp("create_time");
        if (createTime != null) {
            vo.setCreateTime(createTime.toLocalDateTime());
        }
        return vo;
    }
}

