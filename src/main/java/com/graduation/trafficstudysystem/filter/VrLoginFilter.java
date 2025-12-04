package com.graduation.trafficstudysystem.filter;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSON;
import com.graduation.trafficstudysystem.constants.BizConstants;
import com.graduation.trafficstudysystem.utils.JwtUtil;
import com.graduation.trafficstudysystem.utils.Result;

import cn.hutool.core.util.StrUtil;

@WebFilter("/vr-api")
public class VrLoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;

        // ログイン処理の場合はそのまま通過させる
        if (request.getRequestURI().contains("login")) {
            filterChain.doFilter(servletRequest, servletResponse);
        }

        HttpServletResponse response = (HttpServletResponse) servletResponse;
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        PrintWriter writer = response.getWriter();

        String token = request.getHeader(BizConstants.VR_LOGIN_HEADER);
        if (StrUtil.isBlank(token)) {
            // 未ログインの場合はエラーを返す
            writer.write(JSON.toJSONString(Result.error(Result.UNAUTHORIZED_CODE, "UnAuthorization")));
        }

        // トークンを検証する
        if (!JwtUtil.validateToken(token)) {
            // トークンが不正な場合
            writer.write(JSON.toJSONString(Result.error(Result.UNAUTHORIZED_CODE, "UnAuthorization")));
        }

        // 処理を続行
        filterChain.doFilter(servletRequest, servletResponse);
    }

}