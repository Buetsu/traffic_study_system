package com.graduation.trafficstudysystem.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.graduation.trafficstudysystem.dao.TrainingRecordDao;
import com.graduation.trafficstudysystem.dao.TrainingRecordItemDao;
import com.graduation.trafficstudysystem.dao.impl.TrainingRecordDaoImpl;
import com.graduation.trafficstudysystem.dao.impl.TrainingRecordItemDaoImpl;
import com.graduation.trafficstudysystem.domain.dto.CreateTrainingDTO;
import com.graduation.trafficstudysystem.domain.dto.SubmitResultDTO;
import com.graduation.trafficstudysystem.domain.dto.SubmitTrainingRecordDTO;
import com.graduation.trafficstudysystem.domain.po.TrainingRecord;
import com.graduation.trafficstudysystem.domain.po.TrainingRecordItem;
import com.graduation.trafficstudysystem.domain.vo.TrainingRecordVO;
import com.graduation.trafficstudysystem.service.TrainingRecordService;

/**
 * 訓練記録サービスの実装クラス
 */
public class TrainingRecordServiceImpl implements TrainingRecordService {
    
    private final TrainingRecordDao trainingRecordDao = new TrainingRecordDaoImpl();
    private final TrainingRecordItemDao trainingRecordItemDao = new TrainingRecordItemDaoImpl();
    
    @Override
    public Long createTraining(CreateTrainingDTO dto) throws Exception {
        // 1. パラメータチェック
        if (dto.getStudentId() == null) {
            throw new IllegalArgumentException("学生IDは必須です。");
        }
        
        if (dto.getItemNum() == null || dto.getItemNum() <= 0) {
            throw new IllegalArgumentException("問題数は1以上である必要があります。");
        }
        
        // 2. TrainingRecord の作成
        TrainingRecord trainingRecord = new TrainingRecord();
        trainingRecord.setStudentId(dto.getStudentId());
        trainingRecord.setItemNum(dto.getItemNum());
        
        // 訓練日付の処理
        if (dto.getTrainingDate() != null && !dto.getTrainingDate().trim().isEmpty()) {
            try {
                LocalDate date = LocalDate.parse(dto.getTrainingDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                trainingRecord.setTrainingDate(date.atStartOfDay());
            } catch (Exception e) {
                throw new IllegalArgumentException("日付形式が不正です（形式：yyyy-MM-dd）。");
            }
        } else {
            // デフォルトは現在日時
            trainingRecord.setTrainingDate(LocalDateTime.now());
        }
        
        // 訓練時間
        if (dto.getTrainingDuration() != null && dto.getTrainingDuration() > 0) {
            trainingRecord.setTrainingDuration(dto.getTrainingDuration());
        }
        
        // 初期スコアは null（後で計算）
        trainingRecord.setScore(null);
        trainingRecord.setCreateTime(LocalDateTime.now());
        
        // 3. DBへ挿入
        Long trainingId = trainingRecordDao.insert(trainingRecord);
        
        if (trainingId == null) {
            throw new RuntimeException("訓練記録の作成に失敗しました。");
        }
        
        return trainingId;
    }
    
    @Override
    public SubmitResultDTO submitTrainingRecord(SubmitTrainingRecordDTO dto) {
        // 1. パラメータチェック
        if (dto.getTrainingId() == null) {
            throw new IllegalArgumentException("訓練記録IDは必須です。");
        }
        
        if (dto.getCurrentNum() == null || dto.getCurrentNum() <= 0) {
            throw new IllegalArgumentException("問題番号は1以上である必要があります。");
        }
        
        if (dto.getIfRight() == null) {
            throw new IllegalArgumentException("解答結果は必須です。");
        }
        
        // 2. 訓練記録が存在するか確認
        TrainingRecord trainingRecord = trainingRecordDao.selectById(dto.getTrainingId());
        if (trainingRecord == null) {
            throw new IllegalArgumentException("訓練記録が存在しません。");
        }
        
        // 3. TrainingRecordItem の作成
        TrainingRecordItem item = new TrainingRecordItem();
        item.setTrainingId(dto.getTrainingId());
        item.setCurrentNum(dto.getCurrentNum());
        item.setIfRight(dto.getIfRight());
        
        // 提出時間処理
        if (dto.getSubmitTime() != null && !dto.getSubmitTime().trim().isEmpty()) {
            try {
                LocalDateTime submitTime = LocalDateTime.parse(dto.getSubmitTime(), 
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                item.setSubmitTime(submitTime);
            } catch (Exception e) {
                throw new IllegalArgumentException("提出時間の形式が不正です（形式：yyyy-MM-dd HH:mm:ss）。");
            }
        } else {
            item.setSubmitTime(LocalDateTime.now());
        }
        
        // 4. 明細の登録
        int result = trainingRecordItemDao.insert(item);
        if (result <= 0) {
            throw new RuntimeException("解答結果の登録に失敗しました。");
        }
        
        // 5. 現在の進捗を取得
        int completedCount = trainingRecordItemDao.countByTrainingId(dto.getTrainingId());
        String progress = completedCount + "/" + trainingRecord.getItemNum();
        
        // 6. 結果DTOの構築
        SubmitResultDTO resultDTO = new SubmitResultDTO();
        resultDTO.setCurrentNum(dto.getCurrentNum());
        resultDTO.setIfRight(dto.getIfRight());
        resultDTO.setProgress(progress);
        
        return resultDTO;
    }

    @Override
    public List<TrainingRecordVO> listRecords(String keyword) {
        List<TrainingRecordVO> list = trainingRecordDao.listWithDetail(keyword);
        if (list != null) {
            for (TrainingRecordVO vo : list) {
                fillLevelAndSummary(vo);
            }
        }
        return list;
    }

    @Override
    public TrainingRecordVO getRecordDetail(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("訓練記録IDは必須です。");
        }
        TrainingRecordVO vo = trainingRecordDao.findDetail(id);
        if (vo == null) {
            throw new IllegalArgumentException("訓練記録が存在しません。");
        }
        fillLevelAndSummary(vo);
        return vo;
    }

    @Override
    public void deleteRecord(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("訓練記録IDは必須です。");
        }
        trainingRecordItemDao.deleteByTrainingId(id);
        int rows = trainingRecordDao.delete(id);
        if (rows <= 0) {
            throw new IllegalArgumentException("訓練記録が存在しない、または既に削除されています。");
        }
    }

    /**
     * スコア／正答率に基づき評価レベルと診断サマリーを設定
     */
    private void fillLevelAndSummary(TrainingRecordVO vo) {
        if (vo == null) {
            return;
        }
        double baseScore = -1;
        if (vo.getScore() != null) {
            baseScore = vo.getScore();
        } else if (vo.getAccuracy() != null) {
            baseScore = vo.getAccuracy() * 100;
        }

        String level;
        String levelText;
        if (baseScore >= 90) {
            level = "excellent";
            levelText = "優秀";
        } else if (baseScore >= 80) {
            level = "good";
            levelText = "良好";
        } else if (baseScore >= 60) {
            level = "pass";
            levelText = "合格";
        } else {
            level = "need_improve";
            levelText = "改善が必要";
        }

        vo.setLevel(level);
        vo.setLevelText(levelText);
        vo.setSummary(summaryByLevel(level));
    }

    /**
     * 各レベルに対応した診断文言
     */
    private String summaryByLevel(String level) {
        switch (level) {
            case "excellent":
                return "交通安全訓練において非常に優れた理解と判断力を示しています。「止まる」「見る」「待つ」などの基本行動が安定しており、今後は応用的な場面にも積極的に挑戦することをおすすめします。";
            case "good":
                return "全体的に良い理解を示しており、基礎的な交通安全行動は概ね習得できています。複雑な状況や突発場面での判断に若干の改善余地があるため、追加のシミュレーション訓練を行うとさらに効果的です。";
            case "pass":
                return "交通安全に関する基本意識は一定程度ありますが、観察や判断、ルールの適用において課題が残っています。指導者のサポートのもと、重点的な復習と反復練習を行うことを推奨します。";
            default:
                return "複数の交通安全行動に課題が見られ、状況把握や反応に遅れが生じることがあります。まずは基礎的な理論を再確認し、段階的なVR訓練と個別指導を組み合わせることで改善が期待できます。";
        }
    }
}