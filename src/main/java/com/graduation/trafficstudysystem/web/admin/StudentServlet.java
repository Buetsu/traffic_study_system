package com.graduation.trafficstudysystem.web.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.graduation.trafficstudysystem.domain.po.Parent;
import com.graduation.trafficstudysystem.domain.po.School;
import com.graduation.trafficstudysystem.domain.po.StudentUser;
import com.graduation.trafficstudysystem.domain.vo.StudentVO;
import com.graduation.trafficstudysystem.service.ParentService;
import com.graduation.trafficstudysystem.service.SchoolService;
import com.graduation.trafficstudysystem.service.StudentManageService;
import com.graduation.trafficstudysystem.service.impl.ParentServiceImpl;
import com.graduation.trafficstudysystem.service.impl.SchoolServiceImpl;
import com.graduation.trafficstudysystem.service.impl.StudentManageServiceImpl;

/**
 * 学生管理 Servlet
 */
@WebServlet("/admin/students")
public class StudentServlet extends HttpServlet {

    private final StudentManageService studentManageService = new StudentManageServiceImpl();
    private final SchoolService schoolService = new SchoolServiceImpl();
    private final ParentService parentService = new ParentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String keyword = request.getParameter("keyword");
        String editId = request.getParameter("editId");
        StudentVO editStudent = null;
        if (editId != null && !editId.trim().isEmpty()) {
            try {
                editStudent = studentManageService.getDetail(Long.valueOf(editId));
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

        loadPageData(request, keyword, editStudent);
        request.getRequestDispatcher("/admin/students.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        try {
            if ("create".equals(action)) {
                StudentUser student = buildStudentFromRequest(request);
                studentManageService.create(student);
                setSuccessAndRedirect(request, response, "学生の新規登録に成功しました");
                return;
            }
            if ("update".equals(action)) {
                StudentUser student = buildStudentFromRequest(request);
                studentManageService.update(student);
                setSuccessAndRedirect(request, response, "学生情報を更新しました");
                return;
            }
            if ("delete".equals(action)) {
                String idStr = request.getParameter("id");
                if (idStr == null || idStr.trim().isEmpty()) {
                    throw new IllegalArgumentException("学生IDは必須です");
                }
                studentManageService.delete(Long.valueOf(idStr));
                setSuccessAndRedirect(request, response, "学生の削除に成功しました");
                return;
            }
            throw new IllegalArgumentException("サポートされていない操作タイプです");
        } catch (IllegalArgumentException e) {
            StudentUser formModel = buildStudentFromRequestSafely(request);
            request.setAttribute("formError", e.getMessage());
            request.setAttribute("formData", formModel);
            loadPageData(request, request.getParameter("keyword"), null);
            request.getRequestDispatcher("/admin/students.jsp").forward(request, response);
        } catch (Exception e) {
            StudentUser formModel = buildStudentFromRequestSafely(request);
            request.setAttribute("formError", "システムエラーが発生しました。しばらくしてから再度お試しください");
            request.setAttribute("formData", formModel);
            loadPageData(request, request.getParameter("keyword"), null);
            request.getRequestDispatcher("/admin/students.jsp").forward(request, response);
        }
    }

    private void loadPageData(HttpServletRequest request, String keyword, StudentVO editStudent) {
        List<StudentVO> students = studentManageService.list(keyword);
        List<School> schools = schoolService.list(null);
        List<Parent> parents = parentService.list(null);
        request.setAttribute("students", students);
        request.setAttribute("schools", schools);
        request.setAttribute("parents", parents);
        request.setAttribute("keyword", keyword);
        if (editStudent != null && editStudent.getId() != null) {
            request.setAttribute("editStudent", editStudent);
        }
    }

    private void setSuccessAndRedirect(HttpServletRequest request, HttpServletResponse response, String message) throws IOException {
        request.getSession().setAttribute("successMsg", message);
        response.sendRedirect(request.getContextPath() + "/admin/students");
    }

    private StudentUser buildStudentFromRequest(HttpServletRequest request) {
        StudentUser student = buildStudentFromRequestSafely(request);
        if (student.getId() == null && "update".equals(request.getParameter("action"))) {
            throw new IllegalArgumentException("学生IDは必須です");
        }
        return student;
    }

    private StudentUser buildStudentFromRequestSafely(HttpServletRequest request) {
        StudentUser student = new StudentUser();
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.trim().isEmpty()) {
            student.setId(Long.valueOf(idStr));
        }
        student.setSno(trimToNull(request.getParameter("sno")));
        student.setFirstName(trimToNull(request.getParameter("firstName")));
        student.setLastName(trimToNull(request.getParameter("lastName")));
        String gender = request.getParameter("gender");
        if (gender != null && !gender.isEmpty()) {
            student.setGender("1".equals(gender));
        }
        student.setClassName(trimToNull(request.getParameter("className")));
        String schoolId = request.getParameter("schoolId");
        if (schoolId != null && !schoolId.trim().isEmpty()) {
            student.setSchoolId(Long.valueOf(schoolId));
        }
        String parentId = request.getParameter("parentId");
        if (parentId != null && !parentId.trim().isEmpty()) {
            student.setParentId(Long.valueOf(parentId));
        }
        String status = request.getParameter("status");
        if (status != null && !status.isEmpty()) {
            student.setStatus("1".equals(status));
        }
        return student;
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}