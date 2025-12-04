package com.graduation.trafficstudysystem.web.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.graduation.trafficstudysystem.domain.po.AdminUser;
import com.graduation.trafficstudysystem.domain.po.Parent;
import com.graduation.trafficstudysystem.service.ParentService;
import com.graduation.trafficstudysystem.service.impl.ParentServiceImpl;

/**
 * 保護者管理用Servlet
 */
@WebServlet("/admin/parents")
public class ParentServlet extends HttpServlet {

    private final ParentService parentService = new ParentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!ensureParentManageRole(request, response)) {
            return;
        }
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String keyword = request.getParameter("keyword");
        String editId = request.getParameter("editId");
        Parent editParent = null;
        if (editId != null && !editId.trim().isEmpty()) {
            try {
                editParent = parentService.getById(Long.valueOf(editId));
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

        loadPageData(request, keyword, editParent);
        request.getRequestDispatcher("/admin/parents.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!ensureParentManageRole(request, response)) {
            return;
        }
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        try {
            if ("create".equals(action)) {
                Parent parent = buildParentFromRequest(request);
                parentService.create(parent);
                setSuccessAndRedirect(request, response, "保護者を新規登録しました。");
                return;
            }
            if ("update".equals(action)) {
                Parent parent = buildParentFromRequest(request);
                parentService.update(parent);
                setSuccessAndRedirect(request, response, "保護者情報を更新しました。");
                return;
            }
            if ("delete".equals(action)) {
                String idStr = request.getParameter("id");
                if (idStr == null || idStr.trim().isEmpty()) {
                    throw new IllegalArgumentException("保護者IDは必須です。");
                }
                parentService.delete(Long.valueOf(idStr));
                setSuccessAndRedirect(request, response, "保護者を削除しました。");
                return;
            }
            throw new IllegalArgumentException("サポートされていない操作種別です。");
        } catch (IllegalArgumentException e) {
            Parent formModel = buildParentFromRequestSafely(request);
            request.setAttribute("formError", e.getMessage());
            request.setAttribute("formData", formModel);
            loadPageData(request, request.getParameter("keyword"), formModel);
            request.getRequestDispatcher("/admin/parents.jsp").forward(request, response);
        } catch (Exception e) {
            Parent formModel = buildParentFromRequestSafely(request);
            request.setAttribute("formError", "システムエラーが発生しました。しばらくしてから再度お試しください。");
            request.setAttribute("formData", formModel);
            loadPageData(request, request.getParameter("keyword"), formModel);
            request.getRequestDispatcher("/admin/parents.jsp").forward(request, response);
        }
    }

    private void loadPageData(HttpServletRequest request, String keyword, Parent editParent) {
        List<Parent> parents = parentService.list(keyword);
        request.setAttribute("parents", parents);
        request.setAttribute("keyword", keyword);
        if (editParent != null && editParent.getId() != null) {
            request.setAttribute("editParent", editParent);
        }
    }

    private void setSuccessAndRedirect(HttpServletRequest request, HttpServletResponse response, String message) throws IOException {
        request.getSession().setAttribute("successMsg", message);
        response.sendRedirect(request.getContextPath() + "/admin/parents");
    }

    private Parent buildParentFromRequest(HttpServletRequest request) {
        Parent parent = buildParentFromRequestSafely(request);
        if (parent.getId() == null && "update".equals(request.getParameter("action"))) {
            throw new IllegalArgumentException("保護者IDは必須です。");
        }
        return parent;
    }

    private Parent buildParentFromRequestSafely(HttpServletRequest request) {
        Parent parent = new Parent();
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.trim().isEmpty()) {
            parent.setId(Long.valueOf(idStr));
        }
        String firstName = request.getParameter("firstName");
        if (firstName != null) {
            parent.setFirstName(firstName.trim());
        }
        String lastName = request.getParameter("lastName");
        if (lastName != null) {
            parent.setLastName(lastName.trim());
        }
        return parent;
    }

    private boolean ensureParentManageRole(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return false;
        }
        Integer userType = (Integer) session.getAttribute("userType");
        AdminUser adminUser = (AdminUser) session.getAttribute("adminUser");
        if (userType == null && adminUser != null) {
            userType = adminUser.getType();
        }
        if (!(Integer.valueOf(0).equals(userType) || Integer.valueOf(1).equals(userType))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "保護者管理画面には開発者または学校管理者のみアクセス可能です。");
            return false;
        }
        return true;
    }
}