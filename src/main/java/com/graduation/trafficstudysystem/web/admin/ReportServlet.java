package com.graduation.trafficstudysystem.web.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.graduation.trafficstudysystem.domain.vo.TrainingRecordVO;
import com.graduation.trafficstudysystem.service.TrainingRecordService;
import com.graduation.trafficstudysystem.service.impl.TrainingRecordServiceImpl;

/**
 * 訓練記録に基づくレポート管理用Servlet
 */
@WebServlet("/admin/reports")
public class ReportServlet extends HttpServlet {

    private final TrainingRecordService trainingRecordService = new TrainingRecordServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String keyword = request.getParameter("keyword");
        List<TrainingRecordVO> records = trainingRecordService.listRecords(keyword);
        request.setAttribute("records", records);
        request.setAttribute("keyword", keyword);
        request.getRequestDispatcher("/admin/reports.jsp").forward(request, response);
    }
}


