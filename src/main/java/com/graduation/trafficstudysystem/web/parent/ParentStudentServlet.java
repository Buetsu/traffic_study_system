package com.graduation.trafficstudysystem.web.parent;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.graduation.trafficstudysystem.domain.po.Parent;
import com.graduation.trafficstudysystem.domain.po.StudentUser;
import com.graduation.trafficstudysystem.domain.vo.StudentVO;
import com.graduation.trafficstudysystem.service.StudentManageService;
import com.graduation.trafficstudysystem.service.impl.StudentManageServiceImpl;

/**
 * 保護者向け - 子どもの情報管理
 */
@WebServlet("/parent/students")
public class ParentStudentServlet extends HttpServlet {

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
        String editId = request.getParameter("editId");
        StudentVO editStudent = null;
        if (editId != null && !editId.trim().isEmpty()) {
            try {
                StudentVO vo = studentManageService.getDetail(Long.valueOf(editId));
                if (vo.getParentId() != null && vo.getParentId().equals(parent.getId())) {
                    editStudent = vo;
                }
            } catch (Exception ignored) {
            }
        }

        HttpSession session = request.getSession(false);
        if (session != null) {
            Object successMsg = session.getAttribute("parentSuccessMsg");
            if (successMsg != null) {
                request.setAttribute("successMsg", successMsg.toString());
                session.removeAttribute("parentSuccessMsg");
            }
        }

        loadPageData(request, parent, keyword, editStudent);
        request.getRequestDispatcher("/parent/students.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Parent parent = requireParentLogin(request, response);
        if (parent == null) {
            return;
        }
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        try {
            if ("create".equals(action)) {
                StudentUser student = buildStudentFromRequest(request, parent.getId(), false);
                studentManageService.create(student);
                setSuccessAndRedirect(request, response, "子どもの新規登録に成功しました");
                return;
            }
            if ("update".equals(action)) {
                StudentUser student = buildStudentFromRequest(request, parent.getId(), true);
                // 不正操作防止のため、当該生徒がログイン中の保護者に紐づいているか確認
                StudentVO vo = studentManageService.getDetail(student.getId());
                if (vo.getParentId() == null || !vo.getParentId().equals(parent.getId())) {
                    throw new IllegalArgumentException("自分に紐づく子どもの情報のみ変更できます");
                }
                studentManageService.update(student);
                setSuccessAndRedirect(request, response, "子どもの情報を更新しました");
                return;
            }
            if ("delete".equals(action)) {
                String idStr = request.getParameter("id");
                if (idStr == null || idStr.trim().isEmpty()) {
                    throw new IllegalArgumentException("学生IDは必須です");
                }
                Long id = Long.valueOf(idStr.trim());
                StudentVO vo = studentManageService.getDetail(id);
                if (vo.getParentId() == null || !vo.getParentId().equals(parent.getId())) {
                    throw new IllegalArgumentException("自分に紐づく子どもの情報のみ削除できます");
                }
                studentManageService.delete(id);
                setSuccessAndRedirect(request, response, "子どもの削除に成功しました");
                return;
            }
            throw new IllegalArgumentException("サポートされていない操作タイプです");
        } catch (IllegalArgumentException e) {
            StudentUser formModel = buildStudentFromRequestSafely(request, parent.getId());
            request.setAttribute("formError", e.getMessage());
            request.setAttribute("formData", formModel);
            loadPageData(request, parent, request.getParameter("keyword"), null);
            request.getRequestDispatcher("/parent/students.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            StudentUser formModel = buildStudentFromRequestSafely(request, parent.getId());
            request.setAttribute("formError", "システムエラーが発生しました。しばらくしてからもう一度お試しください");
            request.setAttribute("formData", formModel);
            loadPageData(request, parent, request.getParameter("keyword"), null);
            request.getRequestDispatcher("/parent/students.jsp").forward(request, response);
        }
    }

    private void loadPageData(HttpServletRequest request, Parent parent, String keyword, StudentVO editStudent) {
        List<StudentVO> all = studentManageService.list(keyword);
        List<StudentVO> children = new ArrayList<>();
        if (all != null) {
            for (StudentVO vo : all) {
                if (vo.getParentId() != null && vo.getParentId().equals(parent.getId())) {
                    children.add(vo);
                }
            }
        }
        request.setAttribute("students", children);
        request.setAttribute("keyword", keyword);
        if (editStudent != null && editStudent.getId() != null) {
            request.setAttribute("editStudent", editStudent);
        }
    }

    private void setSuccessAndRedirect(HttpServletRequest request, HttpServletResponse response, String msg) throws IOException {
        request.getSession().setAttribute("parentSuccessMsg", msg);
        response.sendRedirect(request.getContextPath() + "/parent/students");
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

    private StudentUser buildStudentFromRequest(HttpServletRequest request, Long parentId, boolean requireId) {
        StudentUser s = buildStudentFromRequestSafely(request, parentId);
        if (requireId && s.getId() == null) {
            throw new IllegalArgumentException("学生IDは必須です");
        }
        return s;
    }

    private StudentUser buildStudentFromRequestSafely(HttpServletRequest request, Long parentId) {
        StudentUser s = new StudentUser();
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.trim().isEmpty()) {
            try {
                s.setId(Long.valueOf(idStr.trim()));
            } catch (NumberFormatException ignored) {
            }
        }
        s.setSno(trimToNull(request.getParameter("sno")));
        s.setFirstName(trimToNull(request.getParameter("firstName")));
        s.setLastName(trimToNull(request.getParameter("lastName")));
        String genderStr = request.getParameter("gender");
        if ("0".equals(genderStr)) {
            s.setGender(Boolean.FALSE);
        } else if ("1".equals(genderStr)) {
            s.setGender(Boolean.TRUE);
        }
        s.setClassName(trimToNull(request.getParameter("className")));
        String statusStr = request.getParameter("status");
        if ("0".equals(statusStr)) {
            s.setStatus(Boolean.FALSE);
        } else if ("1".equals(statusStr)) {
            s.setStatus(Boolean.TRUE);
        }
        // ログイン中の保護者に強制的に紐づける
        s.setParentId(parentId);
        return s;
    }

    private String trimToNull(String v) {
        if (v == null) return null;
        String t = v.trim();
        return t.isEmpty() ? null : t;
    }
}