package com.graduation.trafficstudysystem.web.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.graduation.trafficstudysystem.domain.vo.TrainingRecordVO;
import com.graduation.trafficstudysystem.service.TrainingRecordService;
import com.graduation.trafficstudysystem.service.impl.TrainingRecordServiceImpl;

/**
 * 訓練記録管理 Servlet
 */
@WebServlet("/admin/records")
public class TrainingRecordServlet extends HttpServlet {

    private final TrainingRecordService trainingRecordService = new TrainingRecordServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String keyword = request.getParameter("keyword");

        HttpSession session = request.getSession(false);
        if (session != null) {
            Object successMsg = session.getAttribute("successMsg");
            if (successMsg != null) {
                request.setAttribute("successMsg", successMsg.toString());
                session.removeAttribute("successMsg");
            }
        }

        List<TrainingRecordVO> records = trainingRecordService.listRecords(keyword);
        request.setAttribute("records", records);
        request.setAttribute("keyword", keyword);
        request.getRequestDispatcher("/admin/records.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            handleDelete(request, response);
            return;
        }
        throw new IllegalArgumentException("サポートされていない操作タイプです");
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String idStr = request.getParameter("id");
        if (idStr == null || idStr.trim().isEmpty()) {
            throw new IllegalArgumentException("訓練記録IDは必須です");
        }
        try {
            trainingRecordService.deleteRecord(Long.valueOf(idStr));
            request.getSession().setAttribute("successMsg", "訓練記録を削除しました");
            response.sendRedirect(request.getContextPath() + "/admin/records");
        } catch (IllegalArgumentException e) {
            request.setAttribute("formError", e.getMessage());
            doGet(request, response);
        }
    }
}