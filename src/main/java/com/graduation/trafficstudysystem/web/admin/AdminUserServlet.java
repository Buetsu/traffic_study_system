package com.graduation.trafficstudysystem.web.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.graduation.trafficstudysystem.dao.SchoolDao;
import com.graduation.trafficstudysystem.dao.impl.SchoolDaoImpl;
import com.graduation.trafficstudysystem.domain.po.AdminUser;
import com.graduation.trafficstudysystem.domain.po.School;
import com.graduation.trafficstudysystem.domain.vo.AdminUserVO;
import com.graduation.trafficstudysystem.service.AdminUserService;
import com.graduation.trafficstudysystem.service.impl.AdminUserServiceImpl;

/**
 * 管理者管理用Servlet（CRUD処理・画面遷移）
 */
@WebServlet("/admin/users")
public class AdminUserServlet extends HttpServlet {

    private final AdminUserService adminUserService = new AdminUserServiceImpl();
    private final SchoolDao schoolDao = new SchoolDaoImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!ensureDeveloperRole(request, response)) {
            return;
        }
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String keyword = request.getParameter("keyword");
        String editId = request.getParameter("editId");
        AdminUser editAdmin = null;
        if (editId != null && !editId.trim().isEmpty()) {
            try {
                editAdmin = adminUserService.getById(Long.valueOf(editId));
            } catch (IllegalArgumentException ignored) {
            }
        }

        HttpSession session = request.getSession(false);
        if (session != null) {
            Object successMsg = session.getAttribute("successMsg");
            if (successMsg != null) {
                request.setAttribute("successMsg", successMsg.toString());
                session.removeAttribute("successMsg");
            }
        }

        loadPageData(request, keyword, editAdmin);
        request.getRequestDispatcher("/admin/admin-users.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!ensureDeveloperRole(request, response)) {
            return;
        }
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        try {
            if ("create".equals(action)) {
                AdminUser adminUser = buildAdminUserFromRequest(request);
                adminUserService.create(adminUser);
                setSuccessAndRedirect(request, response, "管理者を新規登録しました。");
                return;
            }
            if ("update".equals(action)) {
                AdminUser adminUser = buildAdminUserFromRequest(request);
                adminUserService.update(adminUser);
                setSuccessAndRedirect(request, response, "管理者情報を更新しました。");
                return;
            }
            if ("delete".equals(action)) {
                String idStr = request.getParameter("id");
                if (idStr == null || idStr.trim().isEmpty()) {
                    throw new IllegalArgumentException("管理者IDは必須です。");
                }
                adminUserService.delete(Long.valueOf(idStr));
                setSuccessAndRedirect(request, response, "管理者を削除しました。");
                return;
            }
            throw new IllegalArgumentException("サポートされていない操作種別です。");
        } catch (IllegalArgumentException e) {
            AdminUser formModel = buildAdminUserFromRequestSafely(request);
            request.setAttribute("formError", e.getMessage());
            request.setAttribute("formData", formModel);
            loadPageData(request, request.getParameter("keyword"), formModel);
            request.getRequestDispatcher("/admin/admin-users.jsp").forward(request, response);
        } catch (Exception e) {
            AdminUser formModel = buildAdminUserFromRequestSafely(request);
            request.setAttribute("formError", "システムエラーが発生しました。しばらくしてから再度お試しください。");
            request.setAttribute("formData", formModel);
            loadPageData(request, request.getParameter("keyword"), formModel);
            request.getRequestDispatcher("/admin/admin-users.jsp").forward(request, response);
        }
    }

    private void setSuccessAndRedirect(HttpServletRequest request, HttpServletResponse response, String message) throws IOException {
        request.getSession().setAttribute("successMsg", message);
        response.sendRedirect(request.getContextPath() + "/admin/users");
    }

    private AdminUser buildAdminUserFromRequest(HttpServletRequest request) {
        AdminUser adminUser = buildAdminUserFromRequestSafely(request);
        if (adminUser.getId() == null && "update".equals(request.getParameter("action"))) {
            throw new IllegalArgumentException("管理者IDは必須です。");
        }
        return adminUser;
    }

    private AdminUser buildAdminUserFromRequestSafely(HttpServletRequest request) {
        AdminUser adminUser = new AdminUser();
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.trim().isEmpty()) {
            adminUser.setId(Long.valueOf(idStr));
        }
        adminUser.setUserName(request.getParameter("userName"));
        adminUser.setPassword(request.getParameter("password"));
        String schoolId = request.getParameter("schoolId");
        if (schoolId != null && !schoolId.trim().isEmpty()) {
            adminUser.setSchoolId(Long.valueOf(schoolId));
        }
        String typeStr = request.getParameter("type");
        if (typeStr != null && !typeStr.trim().isEmpty()) {
            adminUser.setType(Integer.valueOf(typeStr));
        }
        return adminUser;
    }

    private void loadPageData(HttpServletRequest request, String keyword, AdminUser editAdmin) {
        List<AdminUserVO> adminUsers = adminUserService.listWithSchool(keyword);
        List<School> schools = schoolDao.findAll();
        request.setAttribute("adminUsers", adminUsers);
        request.setAttribute("schools", schools);
        request.setAttribute("keyword", keyword);
        if (editAdmin != null && editAdmin.getId() != null) {
            request.setAttribute("editAdmin", editAdmin);
        }
    }

    private boolean ensureDeveloperRole(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return false;
        }
        Integer userType = (Integer) session.getAttribute("userType");
        AdminUser loginUser = (AdminUser) session.getAttribute("adminUser");
        if (userType == null && loginUser != null) {
            userType = loginUser.getType();
        }
        if (!Integer.valueOf(0).equals(userType)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "管理者管理画面には開発者のみアクセス可能です。");
            return false;
        }
        return true;
    }
}