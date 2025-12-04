<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>管理ダッシュボード - 交通安全学習システム</title>
    <link rel="stylesheet" href="../css/common.css">
    <style>
        body {
            background: #f5f6fa;
        }

        .admin-layout {
            display: flex;
            min-height: 100vh;
        }

        .sidebar {
            width: 250px;
            background: white;
            box-shadow: 2px 0 10px rgba(0, 0, 0, 0.1);
            position: fixed;
            height: 100vh;
            overflow-y: auto;
        }

        .sidebar-header {
            padding: 30px 20px;
            text-align: center;
            border-bottom: 1px solid #eee;
        }

        .sidebar-logo {
            font-size: 48px;
            margin-bottom: 10px;
        }

        .sidebar-title {
            font-size: 18px;
            font-weight: bold;
            color: #667eea;
        }

        .sidebar-menu {
            padding: 20px 0;
        }

        .menu-item {
            padding: 15px 25px;
            color: #333;
            text-decoration: none;
            display: flex;
            align-items: center;
            gap: 12px;
            transition: all 0.3s ease;
            cursor: pointer;
        }

        .menu-item:hover,
        .menu-item.active {
            background: #667eea;
            color: white;
        }

        .menu-section-title {
            padding: 10px 25px;
            font-size: 12px;
            color: #999;
            letter-spacing: 1px;
        }

        .menu-icon {
            font-size: 20px;
        }

        .main-content {
            flex: 1;
            margin-left: 250px;
            padding: 30px;
        }

        .page-header {
            background: white;
            border-radius: 8px;
            padding: 25px;
            margin-bottom: 30px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
        }

        .page-title {
            font-size: 28px;
            font-weight: bold;
            color: #333;
            margin-bottom: 10px;
        }

        .page-subtitle {
            color: #666;
            font-size: 14px;
        }

        .quick-links {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 20px;
            margin-bottom: 30px;
        }

        .quick-link-card {
            background: white;
            border-radius: 8px;
            padding: 30px;
            text-align: center;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
            cursor: pointer;
            transition: all 0.3s ease;
            text-decoration: none;
            border: 1px solid #e9ecef;
        }

        .quick-link-card:hover {
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.12);
            border-color: #667eea;
        }

        .quick-link-icon {
            font-size: 48px;
            margin-bottom: 15px;
        }

        .quick-link-title {
            font-size: 18px;
            font-weight: bold;
            color: #333;
            margin-bottom: 8px;
        }

        .quick-link-desc {
            font-size: 14px;
            color: #666;
        }

        .alert-section {
            background: white;
            border-radius: 8px;
            padding: 25px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
            margin-top: 30px;
        }

        .alert-title {
            font-size: 20px;
            font-weight: bold;
            color: #333;
            margin-bottom: 20px;
            display: flex;
            align-items: center;
            gap: 10px;
        }

        .alert-list {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 15px;
        }

        .alert-item {
            padding: 15px;
            border-radius: 8px;
            border-left: 4px solid #f56565;
            background: #fff5f5;
        }

        .alert-item.warning {
            border-left-color: #fbbf24;
            background: #fffbeb;
        }

        .alert-item.info {
            border-left-color: #3b82f6;
            background: #eff6ff;
        }

        .alert-item.success {
            border-left-color: #22c55e;
            background: #f0fdf4;
        }

        .alert-item-title {
            font-weight: 600;
            color: #333;
            margin-bottom: 8px;
            font-size: 15px;
        }

        .alert-item-content {
            color: #666;
            font-size: 14px;
            line-height: 1.6;
        }

        @media (max-width: 1024px) {
            .sidebar {
                width: 200px;
            }
            .main-content {
                margin-left: 200px;
            }
            .alert-list {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
<jsp:useBean id="now" class="java.util.Date" scope="request" />
<c:set var="userType" value="${sessionScope.userType}" />
<c:if test="${empty userType && not empty sessionScope.adminUser}">
    <c:set var="userType" value="${sessionScope.adminUser.type}" />
</c:if>

    <div class="admin-layout">
        <!-- サイドバー -->
        <div class="sidebar">
            <div class="sidebar-header">
                <div class="sidebar-logo">🚸</div>
                <div class="sidebar-title">管理画面</div>
            </div>
            <nav class="sidebar-menu">
                <a href="dashboard.jsp" class="menu-item active">
                    <span class="menu-icon">🏠</span>
                    <span>ダッシュボード</span>
                </a>
                <a href="${pageContext.request.contextPath}/admin/students" class="menu-item">
                    <span class="menu-icon">👨‍🎓</span>
                    <span>生徒管理</span>
                </a>
                <a href="${pageContext.request.contextPath}/admin/records" class="menu-item">
                    <span class="menu-icon">📝</span>
                    <span>訓練記録</span>
                </a>
                <a href="${pageContext.request.contextPath}/admin/reports" class="menu-item">
                    <span class="menu-icon">📊</span>
                    <span>レポート管理</span>
                </a>
                <a href="${pageContext.request.contextPath}/admin/statistics" class="menu-item">
                    <span class="menu-icon">📈</span>
                    <span>統計分析</span>
                </a>
                <c:if test="${userType == '0' || userType == 0 || userType == '1' || userType == 1}">
                    <div style="border-top: 1px solid #eee; margin: 20px 0;"></div>
                    <div class="menu-section-title">高度な管理</div>
                    <c:if test="${userType == '0' || userType == 0}">
                        <a href="${pageContext.request.contextPath}/admin/users" class="menu-item">
                            <span class="menu-icon">🛠️</span>
                            <span>管理者管理</span>
                        </a>
                        <a href="${pageContext.request.contextPath}/admin/schools" class="menu-item">
                            <span class="menu-icon">🏫</span>
                            <span>学校管理</span>
                        </a>
                    </c:if>
                    <a href="${pageContext.request.contextPath}/admin/parents" class="menu-item">
                        <span class="menu-icon">👪</span>
                        <span>保護者管理</span>
                    </a>
                </c:if>
                <div style="border-top: 1px solid #eee; margin: 20px 0;"></div>
                <a href="../login.jsp" class="menu-item">
                    <span class="menu-icon">🚪</span>
                    <span>ログアウト</span>
                </a>
            </nav>
        </div>

        <!-- メインコンテンツ -->
        <div class="main-content">
            <div class="page-header">
                <div class="page-title">ホーム</div>
                <div class="page-subtitle">
                    📅 今日は
                    <fmt:formatDate value="${now}" pattern="yyyy年MM月dd日 EEEE HH:mm" />
                    | システムは正常に稼働しています
                </div>
            </div>

            <!-- クイックアクセス -->
            <div class="card" style="margin-top: 30px;">
                <div class="card-title">⚡ クイック操作</div>
                <div class="quick-links">
                    <a href="${pageContext.request.contextPath}/admin/students" class="quick-link-card">
                        <div class="quick-link-icon">👨‍🎓</div>
                        <div class="quick-link-title">生徒管理</div>
                        <div class="quick-link-desc">生徒情報の追加・編集・確認</div>
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/records" class="quick-link-card">
                        <div class="quick-link-icon">📝</div>
                        <div class="quick-link-title">訓練記録</div>
                        <div class="quick-link-desc">生徒の訓練履歴を確認</div>
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/reports" class="quick-link-card">
                        <div class="quick-link-icon">📊</div>
                        <div class="quick-link-title">レポート管理</div>
                        <div class="quick-link-desc">診断レポートの検索・ダウンロード</div>
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/statistics" class="quick-link-card">
                        <div class="quick-link-icon">📈</div>
                        <div class="quick-link-title">統計分析</div>
                        <div class="quick-link-desc">データ分析と傾向を確認</div>
                    </a>
                </div>
            </div>

            <!-- アラート／お知らせエリア -->
            <div class="alert-section">
                <div class="alert-title">
                    <span>⚠️</span>
                    <span>システムからの注意・お知らせ</span>
                </div>
                <div class="alert-list">
                    <div class="alert-item">
                        <div class="alert-item-title">🔴 低スコア訓練記録の警告</div>
                        <div class="alert-item-content">
                            一部の生徒で訓練得点が60点未満の記録が確認されています。これらの生徒の学習状況に特に注意し、必要に応じて保護者との面談や個別指導、追加訓練の機会を設けることをおすすめします。
                        </div>
                    </div>
                    <div class="alert-item warning">
                        <div class="alert-item-title">🟡 訓練頻度不足の注意</div>
                        <div class="alert-item-content">
                            訓練回数が少ない生徒がいます。生徒には週2〜3回程度のペースで継続的に訓練を行うよう促し、交通安全に関する知識を定着させることが重要です。保護者向け画面からのリマインド機能も積極的に活用してください。
                        </div>
                    </div>
                    <div class="alert-item info">
                        <div class="alert-item-title">🔵 統計・分析画面の活用推奨</div>
                        <div class="alert-item-content">
                            定期的に統計分析ページを確認し、全体の学習傾向や得点分布を把握することで、共通して弱い項目や課題を早期に発見できます。結果をもとに指導内容や訓練シナリオを見直すことで、教育効果の向上が期待できます。
                        </div>
                    </div>
                    <div class="alert-item">
                        <div class="alert-item-title">🔴 データ保全に関する注意</div>
                        <div class="alert-item-content">
                            生徒情報や訓練記録などは重要なデータです。定期的なバックアップの実施を推奨します。また、生徒情報の更新漏れがないよう適宜メンテナンスし、正確なデータにもとづいた分析が行える状態を保ってください。
                        </div>
                    </div>
                    <div class="alert-item warning">
                        <div class="alert-item-title">🟡 学校と家庭の連携強化</div>
                        <div class="alert-item-content">
                            管理者や教員は、保護者と積極的に情報共有を行うことで、生徒の学習状況を一緒に見守ることができます。訓練結果レポートを共有し、家庭での声かけや復習に協力してもらうことで、交通安全教育の効果がさらに高まります。
                        </div>
                    </div>
                    <div class="alert-item success">
                        <div class="alert-item-title">🟢 システム稼働状況</div>
                        <div class="alert-item-content">
                            現在、システムは正常に稼働しており、各機能も安定しています。今後も良好な利用環境を維持するため、定期的にログや動作状況を確認し、問題があれば早めに対処することをおすすめします。
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>