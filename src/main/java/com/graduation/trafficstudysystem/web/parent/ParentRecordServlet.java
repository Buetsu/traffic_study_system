package com.graduation.trafficstudysystem.web.parent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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
 * 保護者向け - 子どもの訓練記録一覧
 */
@WebServlet("/parent/records")
public class ParentRecordServlet extends HttpServlet {

    private final TrainingRecordService trainingRecordService = new TrainingRecordServiceImpl();
    private final StudentManageService studentManageService = new StudentManageServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Parent parent = requireParentLogin(request, response);
        if (parent == null) {
            return;
        }
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String keyword = request.getParameter("keyword");

        // ログイン中の保護者に紐づく子どもの学生ID集合
        List<StudentVO> allStudents = studentManageService.list(null);
        Set<Long> childIds = new HashSet<>();
        if (allStudents != null) {
            for (StudentVO vo : allStudents) {
                if (vo.getParentId() != null && vo.getParentId().equals(parent.getId())) {
                    childIds.add(vo.getId());
                }
            }
        }

        List<TrainingRecordVO> allRecords = trainingRecordService.listRecords(keyword);
        List<TrainingRecordVO> records = new ArrayList<>();
        if (allRecords != null && !childIds.isEmpty()) {
            for (TrainingRecordVO r : allRecords) {
                if (r.getStudentId() != null && childIds.contains(r.getStudentId())) {
                    records.add(r);
                }
            }
        }

        request.setAttribute("records", records);
        request.setAttribute("keyword", keyword);
        request.getRequestDispatcher("/parent/records.jsp").forward(request, response);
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
}