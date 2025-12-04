package com.graduation.trafficstudysystem.web.vr;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.graduation.trafficstudysystem.service.StudentUserService;
import com.graduation.trafficstudysystem.service.impl.StudentUserServiceImpl;
import com.graduation.trafficstudysystem.utils.Result;

/**
 * 学生ログイン Servlet（VR側で使用）
 */
@WebServlet("/vr-api/studentLogin")
public class StudentLoginServlet extends HttpServlet {
    
    private StudentUserService studentUserService = new StudentUserServiceImpl();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // リクエストとレスポンスの文字コードを設定
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        PrintWriter out = response.getWriter();
        Result<String> result;
        
        try {
            // 1. リクエストパラメータを取得
            String sno = request.getParameter("sno");
            
            // 2. パラメータチェック
            if (sno == null || sno.trim().isEmpty()) {
                result = Result.error(400, "学籍番号は必須です");
                out.write(result.toJSON());
                return;
            }
            
            // 3. Service を呼び出してログイン処理を実行
            String token = studentUserService.login(sno);
            
            // 4. 成功レスポンスを返却
            result = Result.success("ログインに成功しました", token);
            out.write(result.toJSON());
            
        } catch (Exception e) {
            // 5. 例外処理
            e.printStackTrace();
            result = Result.error(e.getMessage());
            out.write(result.toJSON());
        } finally {
            if (out != null) {
                out.flush();
                out.close();
            }
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();
        Result<String> result = Result.error(405, "GETリクエストはサポートされていません。POST メソッドを使用してください");
        out.write(result.toJSON());
        out.flush();
        out.close();
    }
}