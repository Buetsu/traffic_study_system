package com.graduation.trafficstudysystem.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import com.graduation.trafficstudysystem.dao.TrainingRecordItemDao;
import com.graduation.trafficstudysystem.domain.po.TrainingRecordItem;
import com.graduation.trafficstudysystem.utils.DbUtil;

/**
 * 訓練記録明細DAO実装クラス
 */
public class TrainingRecordItemDaoImpl implements TrainingRecordItemDao {
    
    @Override
    public int insert(TrainingRecordItem item) {
        String sql = "INSERT INTO training_record_item (training_id, if_right, current_num, submit_time) " +
                     "VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, item.getTrainingId());
            pstmt.setBoolean(2, item.getIfRight());
            pstmt.setInt(3, item.getCurrentNum());
            pstmt.setTimestamp(4, item.getSubmitTime() == null ? Timestamp.valueOf(LocalDateTime.now()) : Timestamp.valueOf(item.getSubmitTime()));
            
            return pstmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("插入训练记录明细失败", e);
        }
    }
    
    @Override
    public int countByTrainingId(Long trainingId) {
        String sql = "SELECT COUNT(*) FROM training_record_item WHERE training_id = ?";
        
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, trainingId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("统计训练记录明细失败", e);
        }
        
        return 0;
    }

    @Override
    public int deleteByTrainingId(Long trainingId) {
        String sql = "DELETE FROM training_record_item WHERE training_id = ?";
        try (Connection conn = DbUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, trainingId);
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("删除训练记录明细失败", e);
        }
    }
}

