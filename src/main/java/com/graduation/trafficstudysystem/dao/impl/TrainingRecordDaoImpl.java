package com.graduation.trafficstudysystem.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.graduation.trafficstudysystem.dao.TrainingRecordDao;
import com.graduation.trafficstudysystem.domain.po.TrainingRecord;
import com.graduation.trafficstudysystem.domain.vo.TrainingRecordVO;
import com.graduation.trafficstudysystem.utils.DbUtil;

/**
 * 訓練記録DAO実装クラス
 */
public class TrainingRecordDaoImpl implements TrainingRecordDao {

    @Override
    public Long insert(TrainingRecord trainingRecord) throws Exception {
        String sql = "INSERT INTO training_record (student_id, training_date, item_num, score, training_duration, create_time) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        Connection conn = DbUtil.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        pstmt.setLong(1, trainingRecord.getStudentId());
        pstmt.setTimestamp(2, trainingRecord.getTrainingDate() == null ? null : Timestamp.valueOf(trainingRecord.getTrainingDate()));
        pstmt.setInt(3, trainingRecord.getItemNum());
        pstmt.setObject(4, trainingRecord.getScore());
        pstmt.setObject(5, trainingRecord.getTrainingDuration());
        pstmt.setTimestamp(6, trainingRecord.getCreateTime() == null ? Timestamp.valueOf(LocalDateTime.now()) : Timestamp.valueOf(trainingRecord.getCreateTime()));

        int affectedRows = pstmt.executeUpdate();

        if (affectedRows > 0) {
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getLong(1);
                }
            }
        }
        conn.close();
        pstmt.close();
        return null;
    }

    @Override
    public TrainingRecord selectById(Long id) {
        String sql = "SELECT id, student_id, training_date, item_num, score, training_duration, create_time " +
                "FROM training_record WHERE id = ?";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToTrainingRecord(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("查询训练记录失败", e);
        }

        return null;
    }

    @Override
    public List<TrainingRecordVO> listWithDetail(String keyword) {
        StringBuilder sql = new StringBuilder(baseSelectSql());
        boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();
        if (hasKeyword) {
            sql.append("WHERE s.sno LIKE ? OR s.first_name LIKE ? OR s.last_name LIKE ? OR sch.school_name LIKE ? ");
        }
        sql.append(groupByClause()).append(" ORDER BY tr.training_date DESC, tr.create_time DESC");

        List<TrainingRecordVO> result = new ArrayList<>();
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            if (hasKeyword) {
                String like = "%" + keyword.trim() + "%";
                pstmt.setString(1, like);
                pstmt.setString(2, like);
                pstmt.setString(3, like);
                pstmt.setString(4, like);
            }
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    result.add(buildVo(rs));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("查询训练记录失败", e);
        }
        return result;
    }

    @Override
    public TrainingRecordVO findDetail(Long id) {
        String sql = baseSelectSql() + "WHERE tr.id = ? " + groupByClause();
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return buildVo(rs);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("查询训练记录详情失败", e);
        }
        return null;
    }

    @Override
    public int delete(Long id) {
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM training_record WHERE id = ?")) {
            pstmt.setLong(1, id);
            return pstmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("删除训练记录失败", e);
        }
    }

    @Override
    public int update(TrainingRecord trainingRecord) {
        String sql = "UPDATE training_record SET student_id = ?, training_date = ?, item_num = ?, " +
                "score = ?, training_duration = ? WHERE id = ?";

        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, trainingRecord.getStudentId());
            pstmt.setTimestamp(2, trainingRecord.getTrainingDate() == null ? null : Timestamp.valueOf(trainingRecord.getTrainingDate()));
            pstmt.setInt(3, trainingRecord.getItemNum());
            pstmt.setObject(4, trainingRecord.getScore());
            pstmt.setObject(5, trainingRecord.getTrainingDuration());
            pstmt.setLong(6, trainingRecord.getId());

            return pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("更新训练记录失败", e);
        }
    }

    /**
     * 将ResultSet映射为TrainingRecord对象
     */
    private TrainingRecord mapResultSetToTrainingRecord(ResultSet rs) throws SQLException {
        TrainingRecord record = new TrainingRecord();
        record.setId(rs.getLong("id"));
        record.setStudentId(rs.getLong("student_id"));

        Timestamp trainingDate = rs.getTimestamp("training_date");
        record.setTrainingDate(trainingDate == null ? null : trainingDate.toLocalDateTime());

        record.setItemNum(rs.getInt("item_num"));

        Integer score = (Integer) rs.getObject("score");
        record.setScore(score);

        Integer trainingDuration = (Integer) rs.getObject("training_duration");
        record.setTrainingDuration(trainingDuration);

        Timestamp createTime = rs.getTimestamp("create_time");
        record.setCreateTime(createTime == null ? null : createTime.toLocalDateTime());

        return record;
    }

    private String baseSelectSql() {
        return "SELECT tr.id, tr.student_id, s.sno, s.first_name, s.last_name, s.class_name, s.school_id, sch.school_name, " +
                "tr.training_date, tr.training_duration, tr.item_num, tr.score, tr.create_time, " +
                "COUNT(tri.id) AS answered_count, SUM(CASE WHEN tri.if_right THEN 1 ELSE 0 END) AS correct_count " +
                "FROM training_record tr " +
                "LEFT JOIN student_user s ON tr.student_id = s.id " +
                "LEFT JOIN school sch ON s.school_id = sch.id " +
                "LEFT JOIN training_record_item tri ON tri.training_id = tr.id ";
    }

    private String groupByClause() {
        return "GROUP BY tr.id, tr.student_id, s.sno, s.first_name, s.last_name, s.class_name, s.school_id, sch.school_name, " +
                "tr.training_date, tr.training_duration, tr.item_num, tr.score, tr.create_time";
    }

    private TrainingRecordVO buildVo(ResultSet rs) throws Exception {
        TrainingRecordVO vo = new TrainingRecordVO();
        vo.setId(rs.getLong("id"));
        vo.setStudentId((Long) rs.getObject("student_id"));
        vo.setStudentSno(rs.getString("sno"));
        vo.setStudentFirstName(rs.getString("first_name"));
        vo.setStudentLastName(rs.getString("last_name"));
        vo.setClassName(rs.getString("class_name"));
        vo.setSchoolId((Long) rs.getObject("school_id"));
        vo.setSchoolName(rs.getString("school_name"));
        Timestamp trainingDate = rs.getTimestamp("training_date");
        if (trainingDate != null) {
            vo.setTrainingDate(trainingDate.toLocalDateTime());
        }
        vo.setTrainingDuration((Integer) rs.getObject("training_duration"));
        vo.setItemNum((Integer) rs.getObject("item_num"));
        vo.setScore((Integer) rs.getObject("score"));
        Timestamp createTime = rs.getTimestamp("create_time");
        if (createTime != null) {
            vo.setCreateTime(createTime.toLocalDateTime());
        }
        int answered = rs.getInt("answered_count");
        vo.setAnsweredCount(rs.wasNull() ? 0 : answered);
        int correct = rs.getInt("correct_count");
        vo.setCorrectCount(rs.wasNull() ? 0 : correct);
        if (vo.getItemNum() != null && vo.getItemNum() > 0 && vo.getCorrectCount() != null) {
            vo.setAccuracy(vo.getCorrectCount() * 1.0 / vo.getItemNum());
        }
        return vo;
    }
}

