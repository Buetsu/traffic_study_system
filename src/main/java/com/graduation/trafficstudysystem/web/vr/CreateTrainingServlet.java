package com.graduation.trafficstudysystem.web.vr;

import java.io.BufferedReader;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSON;
import com.graduation.trafficstudysystem.domain.dto.CreateTrainingDTO;
import com.graduation.trafficstudysystem.service.TrainingRecordService;
import com.graduation.trafficstudysystem.service.impl.TrainingRecordServiceImpl;
import com.graduation.trafficstudysystem.utils.Result;

/**
 * 訓練記録作成 Servlet
 */
@WebServlet("/vr-api/createTraining")
public class CreateTrainingServlet extends HttpServlet {

    private final TrainingRecordService trainingRecordService = new TrainingRecordServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // リクエストとレスポンスの文字コードを設定
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        // リクエストボディを読み込み
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = request.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }

        // JSON を解析
        CreateTrainingDTO dto = JSON.parseObject(sb.toString(), CreateTrainingDTO.class);

        // Service を呼び出して訓練記録を作成
        Long trainingId = null;
        try {
            trainingId = trainingRecordService.createTraining(dto);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // 成功レスポンスを返却
        Result<Long> result = Result.success("訓練記録の作成に成功しました", trainingId);
        response.getWriter().write(result.toJSON());
    }
}