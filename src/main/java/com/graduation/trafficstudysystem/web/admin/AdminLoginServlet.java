package com.graduation.trafficstudysystem.web.admin;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.graduation.trafficstudysystem.domain.po.AdminUser;
import com.graduation.trafficstudysystem.service.AdminUserService;
import com.graduation.trafficstudysystem.service.impl.AdminUserServiceImpl;

/**
 * 管理者ログイン用Servlet
 * リクエストパス：/admin/login
 * リクエストメソッド：POST
 */
@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {
    
    private final AdminUserService adminUserService = new AdminUserServiceImpl();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // リクエスト・レスポンスの文字コード設定
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        try {
            // 1. リクエストパラメータの取得
            String userName = request.getParameter("username");
            String password = request.getParameter("password");
            String type = request.getParameter("type");
            request.setAttribute("type", type);
            
            // 2. 入力チェック
            if (userName == null || userName.trim().isEmpty()) {
                request.setAttribute("errorMsg", "ユーザー名は必須です。");
                request.setAttribute("activeTab", "admin");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }
            
            if (password == null || password.trim().isEmpty()) {
                request.setAttribute("errorMsg", "パスワードは必須です。");
                request.setAttribute("activeTab", "admin");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }

            if (type == null || type.trim().isEmpty()) {
                request.setAttribute("errorMsg", "ユーザー種別を選択してください。");
                request.setAttribute("username", userName);
                request.setAttribute("activeTab", "admin");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }

            type = type.trim();
            if (!"0".equals(type) && !"1".equals(type)) {
                request.setAttribute("errorMsg", "ユーザー種別が正しくありません。");
                request.setAttribute("username", userName);
                request.setAttribute("activeTab", "admin");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }

            Integer userType = Integer.valueOf(type);
            
            // 3. サービス呼び出しによるログイン処理
            AdminUser adminUser = adminUserService.login(userName, password, userType);
            
            // 4. ログイン成功時、ユーザー情報をセッションへ保存
            HttpSession session = request.getSession();
            session.setAttribute("adminUser", adminUser);
            session.setAttribute("userName", adminUser.getUserName());
            session.setAttribute("userId", adminUser.getId());
            session.setAttribute("userType", userType);
            
            // 5. 管理画面トップへリダイレクト
            response.sendRedirect(request.getContextPath() + "/admin/dashboard.jsp");
            
        } catch (IllegalArgumentException e) {
            // ログイン失敗時：エラーメッセージを設定しログイン画面へフォワード
            request.setAttribute("errorMsg", e.getMessage());
            request.setAttribute("username", request.getParameter("username"));
            request.setAttribute("type", request.getParameter("type"));
            request.setAttribute("activeTab", "admin");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            
        } catch (Exception e) {
            // 想定外エラー
            e.printStackTrace();
            request.setAttribute("errorMsg", "システムエラーが発生しました。しばらくしてから再度お試しください。");
            request.setAttribute("type", request.getParameter("type"));
            request.setAttribute("activeTab", "admin");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // ログイン画面へリダイレクト
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}