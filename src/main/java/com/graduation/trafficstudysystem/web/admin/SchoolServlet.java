package com.graduation.trafficstudysystem.web.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.graduation.trafficstudysystem.domain.po.School;
import com.graduation.trafficstudysystem.service.SchoolService;
import com.graduation.trafficstudysystem.service.impl.SchoolServiceImpl;

/**
 * 学校管理用 Servlet
 * （学校マスタの一覧表示・登録・更新・削除を担当）
 */
@WebServlet("/admin/schools")
public class SchoolServlet extends HttpServlet {

    private final SchoolService schoolService = new SchoolServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String keyword = request.getParameter("keyword");
        String editId = request.getParameter("editId");

        // 編集対象（更新フォーム用）
        School editSchool = null;
        if (editId != null && !editId.trim().isEmpty()) {
            try {
                editSchool = schoolService.getById(Long.valueOf(editId));
            } catch (IllegalArgumentException ignored) {
            }
        }

        // 成功メッセージの表示（Session → Request）
        HttpSession session = request.getSession(false);
        if (session != null) {
            Object successMsg = session.getAttribute("successMsg");
            if (successMsg != null) {
                request.setAttribute("successMsg", successMsg.toString());
                session.removeAttribute("successMsg");
            }
        }

        loadPageData(request, keyword, editSchool);
        request.getRequestDispatcher("/admin/schools.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        try {
            if ("create".equals(action)) {
                // 新規登録
                School school = buildSchoolFromRequest(request);
                schoolService.create(school);
                setSuccessAndRedirect(request, response, "学校を登録しました。");
                return;
            }

            if ("update".equals(action)) {
                // 更新処理
                School school = buildSchoolFromRequest(request);
                schoolService.update(school);
                setSuccessAndRedirect(request, response, "学校情報を更新しました。");
                return;
            }

            if ("delete".equals(action)) {
                // 削除処理
                String idStr = request.getParameter("id");
                if (idStr == null || idStr.trim().isEmpty()) {
                    throw new IllegalArgumentException("学校IDは必須です。");
                }
                schoolService.delete(Long.valueOf(idStr));
                setSuccessAndRedirect(request, response, "学校を削除しました。");
                return;
            }

            throw new IllegalArgumentException("不正な操作です。");

        } catch (IllegalArgumentException e) {
            // バリデーションエラー等
            School formModel = buildSchoolFromRequestSafely(request);
            request.setAttribute("formError", e.getMessage());
            request.setAttribute("formData", formModel);
            loadPageData(request, request.getParameter("keyword"), formModel);
            request.getRequestDispatcher("/admin/schools.jsp").forward(request, response);

        } catch (Exception e) {
            // システムエラー
            School formModel = buildSchoolFromRequestSafely(request);
            request.setAttribute("formError", "システムエラーが発生しました。時間を置いて再度お試しください。");
            request.setAttribute("formData", formModel);
            loadPageData(request, request.getParameter("keyword"), formModel);
            request.getRequestDispatcher("/admin/schools.jsp").forward(request, response);
        }
    }

    /**
     * 一覧・編集フォームに必要なデータの読み込み
     */
    private void loadPageData(HttpServletRequest request, String keyword, School editSchool) {
        List<School> schools = schoolService.list(keyword);
        request.setAttribute("schools", schools);
        request.setAttribute("keyword", keyword);

        if (editSchool != null && editSchool.getId() != null) {
            request.setAttribute("editSchool", editSchool);
        }
    }

    /**
     * 成功メッセージ設定＋リダイレクト
     */
    private void setSuccessAndRedirect(HttpServletRequest request, HttpServletResponse response, String message) throws IOException {
        request.getSession().setAttribute("successMsg", message);
        response.sendRedirect(request.getContextPath() + "/admin/schools");
    }

    /**
     * リクエスト値から School オブジェクトを生成
     */
    private School buildSchoolFromRequest(HttpServletRequest request) {
        School school = buildSchoolFromRequestSafely(request);

        // 更新時はIDが必須
        if (school.getId() == null && "update".equals(request.getParameter("action"))) {
            throw new IllegalArgumentException("学校IDは必須です。");
        }
        return school;
    }

    /**
     * リクエスト値を安全に School モデルへ詰める
     * （バリデーションはService側で実施）
     */
    private School buildSchoolFromRequestSafely(HttpServletRequest request) {
        School school = new School();

        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.trim().isEmpty()) {
            school.setId(Long.valueOf(idStr));
        }

        school.setSchoolName(request.getParameter("schoolName"));
        school.setSchoolCode(request.getParameter("schoolCode"));
        school.setDescription(request.getParameter("description"));

        return school;
    }
}