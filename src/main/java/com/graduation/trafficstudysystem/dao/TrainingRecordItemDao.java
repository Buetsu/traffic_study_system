package com.graduation.trafficstudysystem.dao;

import com.graduation.trafficstudysystem.domain.po.TrainingRecordItem;

/**
 * 訓練記録明細DAOインターフェース
 */
public interface TrainingRecordItemDao {
    
    /**
     * 訓練記録明細を挿入する
     * @param item 訓練記録明細
     * @return 影響を受けた行数
     */
    int insert(TrainingRecordItem item);
    
    /**
     * 訓練IDに基づいて完了した問題数を集計する
     * @param trainingId 訓練ID
     * @return 完了した問題数
     */
    int countByTrainingId(Long trainingId);

    /**
     * 訓練IDに基づいて明細を削除する
     */
    int deleteByTrainingId(Long trainingId);
}