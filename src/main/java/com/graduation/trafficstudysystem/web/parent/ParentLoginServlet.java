package com.graduation.trafficstudysystem.web.parent;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.graduation.trafficstudysystem.domain.po.Parent;
import com.graduation.trafficstudysystem.service.ParentService;
import com.graduation.trafficstudysystem.service.impl.ParentServiceImpl;

/**
 * 保護者ログイン Servlet（処理フローは管理者ログインに準拠）
 */
@WebServlet("/parent/login")
public class ParentLoginServlet extends HttpServlet {

    private final ParentService parentService = new ParentServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        request.setAttribute("firstName", firstName);
        request.setAttribute("lastName", lastName);
        request.setAttribute("activeTab", "parent");

        try {
            Parent parent = parentService.login(firstName, lastName);

            HttpSession session = request.getSession();
            session.setAttribute("parentUser", parent);

            // ログイン後は保護者向けダッシュボードへ遷移
            response.sendRedirect(request.getContextPath() + "/parent/dashboard");
        } catch (IllegalArgumentException e) {
            request.setAttribute("parentErrorMsg", e.getMessage());
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("parentErrorMsg", "システムエラーが発生しました。しばらくしてからもう一度お試しください");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}