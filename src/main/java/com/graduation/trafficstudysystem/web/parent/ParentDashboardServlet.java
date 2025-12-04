package com.graduation.trafficstudysystem.web.parent;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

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
 * 保護者向け 学習状況ダッシュボード
 */
@WebServlet("/parent/dashboard")
public class ParentDashboardServlet extends HttpServlet {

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

        // ログイン中の保護者に紐づく生徒
        List<StudentVO> allStudents = studentManageService.list(null);
        List<StudentVO> children = new ArrayList<>();
        Set<Long> childIds = new HashSet<>();
        if (allStudents != null) {
            for (StudentVO vo : allStudents) {
                if (vo.getParentId() != null && vo.getParentId().equals(parent.getId())) {
                    children.add(vo);
                    if (vo.getId() != null) {
                        childIds.add(vo.getId());
                    }
                }
            }
        }

        // ログイン中の保護者の子どもに該当する訓練記録のみを抽出
        List<TrainingRecordVO> allRecords = trainingRecordService.listRecords(null);
        List<TrainingRecordVO> records = new ArrayList<>();
        if (allRecords != null && !childIds.isEmpty()) {
            for (TrainingRecordVO r : allRecords) {
                if (r.getStudentId() != null && childIds.contains(r.getStudentId())) {
                    records.add(r);
                }
            }
        }

        // サマリーカード用の集計値を算出
        int childCount = children.size();
        int totalTrainings = records.size();

        double sumScore = 0d;
        int scoreCount = 0;
        double sumAccuracy = 0d;
        int accCount = 0;

        int excellent = 0;
        int good = 0;
        int pass = 0;
        int fail = 0;

        for (TrainingRecordVO r : records) {
            if (r.getScore() != null) {
                sumScore += r.getScore();
                scoreCount++;
            }
            if (r.getAccuracy() != null) {
                sumAccuracy += r.getAccuracy();
                accCount++;
            }
            // スコアに基づく評価ランクの分布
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

        double avgScore = scoreCount == 0 ? 0d : (sumScore / scoreCount);
        double avgAccuracy = accCount == 0 ? 0d : (sumAccuracy / accCount);

        // 向上度（最初と直近のスコアから概算）
        double improvementPercent = 0d;
        List<TrainingRecordVO> scoredRecords = new ArrayList<>();
        for (TrainingRecordVO r : records) {
            if (r.getScore() != null && r.getTrainingDate() != null) {
                scoredRecords.add(r);
            }
        }
        if (scoredRecords.size() >= 2) {
            scoredRecords.sort(Comparator.comparing(TrainingRecordVO::getTrainingDate));
            double firstScore = scoredRecords.get(0).getScore();
            double lastScore = scoredRecords.get(scoredRecords.size() - 1).getScore();
            if (firstScore > 0) {
                improvementPercent = (lastScore - firstScore) / firstScore * 100d;
            }
        }

        // 各子どもの直近1週間の訓練回数
        LocalDate today = LocalDate.now();
        LocalDate startDate = today.minusDays(6);
        Map<Long, Integer> cntByStudent = new HashMap<>();
        for (TrainingRecordVO r : records) {
            if (r.getTrainingDate() != null && r.getStudentId() != null) {
                LocalDate d = r.getTrainingDate().toLocalDate();
                if (!d.isBefore(startDate) && !d.isAfter(today)) {
                    Long sid = r.getStudentId();
                    cntByStudent.put(sid, cntByStudent.getOrDefault(sid, 0) + 1);
                }
            }
        }
        List<String> childLabels = new ArrayList<>();
        List<Integer> childCounts = new ArrayList<>();
        for (StudentVO vo : children) {
            if (vo.getId() != null) {
                childLabels.add((vo.getFirstName() == null ? "" : vo.getFirstName())
                        + (vo.getLastName() == null ? "" : vo.getLastName()));
                childCounts.add(cntByStudent.getOrDefault(vo.getId(), 0));
            }
        }

        String childLabelsJs = toJsStringArray(childLabels);
        String childCountsJs = toJsNumberArray(childCounts);

        request.setAttribute("parentName", parent.getFirstName() + parent.getLastName());
        request.setAttribute("childCount", childCount);
        request.setAttribute("totalTrainings", totalTrainings);
        request.setAttribute("avgScore", String.format("%.1f", avgScore));
        request.setAttribute("avgAccuracyPercent", String.format("%.1f", avgAccuracy * 100));
        request.setAttribute("improvementPercent", String.format("%.1f", improvementPercent));

        request.setAttribute("gradeExcellent", excellent);
        request.setAttribute("gradeGood", good);
        request.setAttribute("gradePass", pass);
        request.setAttribute("gradeFail", fail);

        request.setAttribute("childLabels", childLabelsJs);
        request.setAttribute("childCounts", childCountsJs);

        request.getRequestDispatcher("/parent/dashboard.jsp").forward(request, response);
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