package com.graduation.trafficstudysystem.web.vr;

import java.io.BufferedReader;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSON;
import com.graduation.trafficstudysystem.domain.dto.SubmitResultDTO;
import com.graduation.trafficstudysystem.domain.dto.SubmitTrainingRecordDTO;
import com.graduation.trafficstudysystem.service.TrainingRecordService;
import com.graduation.trafficstudysystem.service.impl.TrainingRecordServiceImpl;
import com.graduation.trafficstudysystem.utils.Result;

/**
 * 訓練結果送信 Servlet
 */
@WebServlet("/vr-api/submitTrainingRecord")
public class SubmitTrainingRecordServlet extends HttpServlet {
    
    private final TrainingRecordService trainingRecordService = new TrainingRecordServiceImpl();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // リクエストとレスポンスの文字コードを設定
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        try {
            // リクエストボディを読み込み
            StringBuilder sb = new StringBuilder();
            BufferedReader reader = request.getReader();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            
            // JSON を解析
            SubmitTrainingRecordDTO dto = JSON.parseObject(sb.toString(), SubmitTrainingRecordDTO.class);
            
            // Service を呼び出して訓練結果を登録
            SubmitResultDTO submitResult = trainingRecordService.submitTrainingRecord(dto);
            
            // 成功レスポンスを返却
            Result<SubmitResultDTO> result = Result.success("送信に成功しました", submitResult);
            response.getWriter().write(result.toJSON());
            
        } catch (IllegalArgumentException e) {
            // パラメータチェックエラー
            Result<Object> result = Result.error(e.getMessage());
            response.getWriter().write(result.toJSON());
            
        } catch (Exception e) {
            // その他の例外
            Result<Object> result = Result.error("送信に失敗しました：" + e.getMessage());
            response.getWriter().write(result.toJSON());
        }
    }
}