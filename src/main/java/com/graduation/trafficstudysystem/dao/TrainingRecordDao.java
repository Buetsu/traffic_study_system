package com.graduation.trafficstudysystem.dao;

import java.util.List;

import com.graduation.trafficstudysystem.domain.po.TrainingRecord;
import com.graduation.trafficstudysystem.domain.vo.TrainingRecordVO;

/**
 * 訓練記録DAOインターフェース
 */
public interface TrainingRecordDao {
    
    /**
     * 訓練記録を挿入
     * @param trainingRecord 訓練記録
     * @return 生成された主キーID
     */
    Long insert(TrainingRecord trainingRecord) throws Exception;
    
    /**
     * IDで訓練記録を取得
     * @param id 主キーID
     * @return 訓練記録
     */
    TrainingRecord selectById(Long id);
    
    /**
     * 訓練記録を更新
     * @param trainingRecord 訓練記録
     * @return 影響行数
     */
    int update(TrainingRecord trainingRecord);

    /**
     * 訓練記録ビュー一覧を取得
     */
    List<TrainingRecordVO> listWithDetail(String keyword);

    /**
     * 訓練記録ビューの詳細を取得
     */
    TrainingRecordVO findDetail(Long id);

    /**
     * 訓練記録を削除
     */
    int delete(Long id);
}