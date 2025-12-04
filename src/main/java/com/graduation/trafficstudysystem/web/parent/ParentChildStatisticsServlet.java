package com.graduation.trafficstudysystem.web.parent;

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

import com.graduation.trafficstudysystem.domain.po.Parent;
import com.graduation.trafficstudysystem.domain.vo.StudentVO;
import com.graduation.trafficstudysystem.domain.vo.TrainingRecordVO;
import com.graduation.trafficstudysystem.service.StudentManageService;
import com.graduation.trafficstudysystem.service.TrainingRecordService;
import com.graduation.trafficstudysystem.service.impl.StudentManageServiceImpl;
import com.graduation.trafficstudysystem.service.impl.TrainingRecordServiceImpl;

/**
 * 保護者向け - 子ども一人分の統計情報
 */
@WebServlet("/parent/child-statistics")
public class ParentChildStatisticsServlet extends HttpServlet {

    private final StudentManageService studentManageService = new StudentManageServiceImpl();
    private final TrainingRecordService trainingRecordService = new TrainingRecordServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Parent parent = requireParentLogin(request, response);
        if (parent == null) {
            return;
        }
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String studentIdStr = request.getParameter("id");
        if (studentIdStr == null || studentIdStr.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/parent/students");
            return;
        }

        Long studentId;
        try {
            studentId = Long.valueOf(studentIdStr.trim());
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/parent/students");
            return;
        }

        // 該当の生徒がログイン中の保護者に紐づいているか検証
        StudentVO student = studentManageService.getDetail(studentId);
        if (student == null || student.getParentId() == null || !student.getParentId().equals(parent.getId())) {
            response.sendRedirect(request.getContextPath() + "/parent/students");
            return;
        }

        // 当該生徒の全訓練記録を取得
        List<TrainingRecordVO> allRecords = trainingRecordService.listRecords(null);
        List<TrainingRecordVO> records = new ArrayList<>();
        if (allRecords != null) {
            for (TrainingRecordVO r : allRecords) {
                if (r.getStudentId() != null && r.getStudentId().equals(studentId)) {
                    records.add(r);
                }
            }
        }

        // 訓練回数を集計
        int totalTrainings = records.size();

        // 平均スコアと平均正答率を算出
        double sumScore = 0d;
        int scoreCount = 0;
        double sumAccuracy = 0d;
        int accCount = 0;

        // 評価ランクの分布を集計
        int excellent = 0;
        int good = 0;
        int pass = 0;
        int fail = 0;

        for (TrainingRecordVO r : records) {
            if (r.getScore() != null) {
                sumScore += r.getScore();
                scoreCount++;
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
            if (r.getAccuracy() != null) {
                sumAccuracy += r.getAccuracy();
                accCount++;
            }
        }

        double avgScore = scoreCount == 0 ? 0d : (sumScore / scoreCount);
        double avgAccuracy = accCount == 0 ? 0d : (sumAccuracy / accCount);

        // 直近1週間の訓練回数の推移
        DateTimeFormatter labelFmt = DateTimeFormatter.ofPattern("MM-dd");
        List<String> labels = new ArrayList<>();
        List<Integer> counts = new ArrayList<>();
        Map<LocalDate, Integer> countByDate = new HashMap<>();
        
        for (TrainingRecordVO r : records) {
            if (r.getTrainingDate() != null) {
                LocalDate d = r.getTrainingDate().toLocalDate();
                countByDate.put(d, countByDate.getOrDefault(d, 0) + 1);
            }
        }
        
        LocalDate today = LocalDate.now();
        for (int i = 6; i >= 0; i--) {
            LocalDate d = today.minusDays(i);
            labels.add(labelFmt.format(d));
            counts.add(countByDate.getOrDefault(d, 0));
        }

        String trendLabels = toJsStringArray(labels);
        String trendCounts = toJsNumberArray(counts);

        request.setAttribute("student", student);
        request.setAttribute("totalTrainings", totalTrainings);
        request.setAttribute("avgScore", String.format("%.1f", avgScore));
        request.setAttribute("avgAccuracyPercent", String.format("%.1f", avgAccuracy * 100));
        request.setAttribute("gradeExcellent", excellent);
        request.setAttribute("gradeGood", good);
        request.setAttribute("gradePass", pass);
        request.setAttribute("gradeFail", fail);
        request.setAttribute("trendLabels", trendLabels);
        request.setAttribute("trendCounts", trendCounts);

        request.getRequestDispatcher("/parent/child-statistics.jsp").forward(request, response);
    }

    private Parent requireParentLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return null;
        }
        Parent parent = (Parent) session.getAttribute("parentUser");
        if (parent == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return null;
        }
        return parent;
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