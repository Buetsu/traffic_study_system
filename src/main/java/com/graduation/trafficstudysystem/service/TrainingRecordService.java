package com.graduation.trafficstudysystem.service;

import java.util.List;

import com.graduation.trafficstudysystem.domain.dto.CreateTrainingDTO;
import com.graduation.trafficstudysystem.domain.dto.SubmitResultDTO;
import com.graduation.trafficstudysystem.domain.dto.SubmitTrainingRecordDTO;
import com.graduation.trafficstudysystem.domain.vo.TrainingRecordVO;

/**
 * 訓練記録サービスインターフェース
 */
public interface TrainingRecordService {
    
    /**
     * 訓練記録の作成
     *
     * @param dto 訓練記録作成用DTO
     * @return 訓練記録ID
     */
    Long createTraining(CreateTrainingDTO dto) throws Exception;
    
    /**
     * 訓練結果の登録
     *
     * @param dto 訓練結果送信用DTO
     * @return 登録結果DTO
     */
    SubmitResultDTO submitTrainingRecord(SubmitTrainingRecordDTO dto);

    /**
     * 訓練記録一覧の取得（学生情報を含む）
     *
     * @param keyword 検索キーワード
     * @return 訓練記録ビューのリスト
     */
    List<TrainingRecordVO> listRecords(String keyword);

    /**
     * 訓練記録詳細の取得
     *
     * @param id 訓練記録ID
     * @return 訓練記録詳細ビュー
     */
    TrainingRecordVO getRecordDetail(Long id);

    /**
     * 訓練記録およびその明細の削除
     *
     * @param id 訓練記録ID
     */
    void deleteRecord(Long id);
}