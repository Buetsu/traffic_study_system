package com.graduation.trafficstudysystem.web.admin;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.graduation.trafficstudysystem.domain.po.AdminUser;
import com.graduation.trafficstudysystem.domain.vo.StudentVO;
import com.graduation.trafficstudysystem.domain.vo.TrainingRecordVO;
import com.graduation.trafficstudysystem.service.StudentManageService;
import com.graduation.trafficstudysystem.service.TrainingRecordService;
import com.graduation.trafficstudysystem.service.impl.StudentManageServiceImpl;
import com.graduation.trafficstudysystem.service.impl.TrainingRecordServiceImpl;

/**
 * 統計分析データ用 Servlet
 */
@WebServlet("/admin/statistics")
public class StatisticsServlet extends HttpServlet {

    private final StudentManageService studentManageService = new StudentManageServiceImpl();
    private final TrainingRecordService trainingRecordService = new TrainingRecordServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        if (!ensureLoggedIn(request, response)) {
            return;
        }

        // 学生総数
        List<StudentVO> students = studentManageService.list(null);
        int totalStudents = students != null ? students.size() : 0;

        // 訓練記録
        List<TrainingRecordVO> records = trainingRecordService.listRecords(null);
        int totalTrainings = records != null ? records.size() : 0;

        double sumAccuracy = 0d;
        int accCount = 0;
        double sumScore = 0d;
        int scoreCount = 0;

        int excellent = 0;
        int good = 0;
        int pass = 0;
        int fail = 0;

        if (records != null) {
            for (TrainingRecordVO r : records) {
                if (r.getAccuracy() != null) {
                    sumAccuracy += r.getAccuracy();
                    accCount++;
                }
                if (r.getScore() != null) {
                    sumScore += r.getScore();
                    scoreCount++;
                }
                if (r.getScore() != null) {
                    int s = r.getScore();
                    if (s >= 90) {
                        excellent++;
                    } else if (s >= 80) {
                        good++;
                    } else if (s >= 60) {
                        pass++;
                    } else {
                        fail++;
                    }
                }
            }
        }

        double avgAccuracy = accCount == 0 ? 0d : (sumAccuracy / accCount);
        double avgScore = scoreCount == 0 ? 0d : (sumScore / scoreCount);

        // 直近 1 週間の推移 - 訓練回数
        DateTimeFormatter labelFmt = DateTimeFormatter.ofPattern("MM-dd");
        List<String> labels = new ArrayList<>();
        List<Integer> counts = new ArrayList<>();
        Map<LocalDate, Integer> countByDate = new HashMap<>();
        Map<LocalDate, Double> accuracySumByDate = new HashMap<>();
        Map<LocalDate, Integer> accuracyCntByDate = new HashMap<>();
        Map<LocalDate, Double> scoreSumByDate = new HashMap<>();
        Map<LocalDate, Integer> scoreCntByDate = new HashMap<>();
        
        if (records != null) {
            for (TrainingRecordVO r : records) {
                if (r.getTrainingDate() != null) {
                    LocalDate d = r.getTrainingDate().toLocalDate();
                    countByDate.put(d, countByDate.getOrDefault(d, 0) + 1);
                    
                    if (r.getAccuracy() != null) {
                        accuracySumByDate.put(d, accuracySumByDate.getOrDefault(d, 0d) + r.getAccuracy());
                        accuracyCntByDate.put(d, accuracyCntByDate.getOrDefault(d, 0) + 1);
                    }
                    
                    if (r.getScore() != null) {
                        scoreSumByDate.put(d, scoreSumByDate.getOrDefault(d, 0d) + r.getScore());
                        scoreCntByDate.put(d, scoreCntByDate.getOrDefault(d, 0) + 1);
                    }
                }
            }
        }
        
        LocalDate today = LocalDate.now();
        List<Integer> accuracyTrends = new ArrayList<>();
        List<Integer> scoreTrends = new ArrayList<>();
        
        for (int i = 6; i >= 0; i--) {
            LocalDate d = today.minusDays(i);
            labels.add(labelFmt.format(d));
            counts.add(countByDate.getOrDefault(d, 0));
            
            // 正答率の平均推移
            if (accuracyCntByDate.containsKey(d) && accuracyCntByDate.get(d) > 0) {
                double avgAcc = accuracySumByDate.get(d) / accuracyCntByDate.get(d);
                accuracyTrends.add((int) Math.round(avgAcc * 100));
            } else {
                accuracyTrends.add(0);
            }
            
            // 点数の平均推移
            if (scoreCntByDate.containsKey(d) && scoreCntByDate.get(d) > 0) {
                double avgSc = scoreSumByDate.get(d) / scoreCntByDate.get(d);
                scoreTrends.add((int) Math.round(avgSc));
            } else {
                scoreTrends.add(0);
            }
        }

        // 訓練時間の分布（0-5分、5-10分、10-15分、15-20分、20分以上）
        int duration0_5 = 0;
        int duration5_10 = 0;
        int duration10_15 = 0;
        int duration15_20 = 0;
        int duration20plus = 0;
        
        if (records != null) {
            for (TrainingRecordVO r : records) {
                if (r.getTrainingDuration() != null) {
                    int duration = r.getTrainingDuration(); // 単位：秒
                    int minutes = duration / 60;
                    if (minutes < 5) {
                        duration0_5++;
                    } else if (minutes < 10) {
                        duration5_10++;
                    } else if (minutes < 15) {
                        duration10_15++;
                    } else if (minutes < 20) {
                        duration15_20++;
                    } else {
                        duration20plus++;
                    }
                }
            }
        }

        // 各レベル別の訓練回数
        int excellentCount = 0;
        int goodCount = 0;
        int passCount = 0;
        int failCount = 0;
        
        if (records != null) {
            for (TrainingRecordVO r : records) {
                if (r.getScore() != null) {
                    int s = r.getScore();
                    if (s >= 90) {
                        excellentCount++;
                    } else if (s >= 80) {
                        goodCount++;
                    } else if (s >= 60) {
                        passCount++;
                    } else {
                        failCount++;
                    }
                }
            }
        }

        String trendLabels = toJsStringArray(labels);
        String trendCounts = toJsNumberArray(counts);
        String accuracyTrendsJs = toJsNumberArray(accuracyTrends);
        String scoreTrendsJs = toJsNumberArray(scoreTrends);

        request.setAttribute("totalStudents", totalStudents);
        request.setAttribute("totalTrainings", totalTrainings);
        request.setAttribute("avgAccuracyPercent", String.format("%.1f", avgAccuracy * 100));
        request.setAttribute("avgScore", String.format("%.1f", avgScore));

        request.setAttribute("gradeExcellent", excellent);
        request.setAttribute("gradeGood", good);
        request.setAttribute("gradePass", pass);
        request.setAttribute("gradeFail", fail);

        request.setAttribute("trendLabels", trendLabels);
        request.setAttribute("trendCounts", trendCounts);
        request.setAttribute("accuracyTrends", accuracyTrendsJs);
        request.setAttribute("scoreTrends", scoreTrendsJs);
        
        request.setAttribute("duration0_5", duration0_5);
        request.setAttribute("duration5_10", duration5_10);
        request.setAttribute("duration10_15", duration10_15);
        request.setAttribute("duration15_20", duration15_20);
        request.setAttribute("duration20plus", duration20plus);
        
        request.setAttribute("excellentCount", excellentCount);
        request.setAttribute("goodCount", goodCount);
        request.setAttribute("passCount", passCount);
        request.setAttribute("failCount", failCount);

        request.getRequestDispatcher("/admin/statistics.jsp").forward(request, response);
    }

    private boolean ensureLoggedIn(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return false;
        }
        AdminUser adminUser = (AdminUser) session.getAttribute("adminUser");
        if (adminUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return false;
        }
        return true;
    }

    private String toJsStringArray(List<String> values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append("\"").append(values.get(i)).append("\"");
        }
        return sb.toString();
    }

    private String toJsNumberArray(List<Integer> values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(values.get(i));
        }
        return sb.toString();
    }
}