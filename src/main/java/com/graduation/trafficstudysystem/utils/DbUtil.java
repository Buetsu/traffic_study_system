package com.graduation.trafficstudysystem.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * データベース接続ユーティリティクラス
 */
public class DbUtil {
    
    // データベース接続設定（本番環境では設定ファイル等で管理することが望ましい）
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/traffic_study_system?useUnicode=true&characterEncoding=utf8&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Tokyo";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    
    // スタティックイニシャライザ：ドライバのロード
    static {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("データベースドライバのロードに失敗しました。", e);
        }
    }
    
    /**
     * データベース接続の取得
     *
     * @return Connection オブジェクト
     */
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("データベース接続の取得に失敗しました。", e);
        }
    }
    
    /**
     * リソースのクローズ処理
     *
     * @param conn DBコネクション
     * @param ps   プリペアドステートメント
     * @param rs   結果セット
     */
    public static void close(Connection conn, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException("リソースのクローズに失敗しました。", e);
        }
    }
    
    /**
     * リソースのクローズ処理（結果セットなし）
     *
     * @param conn DBコネクション
     * @param ps   プリペアドステートメント
     */
    public static void close(Connection conn, PreparedStatement ps) {
        close(conn, ps, null);
    }
}