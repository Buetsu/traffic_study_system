<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>レポート管理 - 交通安全学習システム</title>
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
        }

        .menu-item:hover,
        .menu-item.active {
            background: #667eea;
            color: white;
        }

        .menu-icon {
            font-size: 20px;
        }

        .menu-section-title {
            padding: 10px 25px;
            font-size: 12px;
            color: #999;
            letter-spacing: 1px;
        }

        .main-content {
            flex: 1;
            margin-left: 250px;
            padding: 30px;
        }

        .page-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            background: white;
            border-radius: 15px;
            padding: 25px;
            margin-bottom: 30px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
        }

        .filter-bar {
            display: flex;
            gap: 10px;
            margin-bottom: 20px;
            flex-wrap: wrap;
        }

        .filter-item {
            padding: 12px 20px;
            border: 2px solid #e0e0e0;
            border-radius: 25px;
            font-size: 14px;
        }

        .reports-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
            gap: 20px;
        }

        .report-card {
            background: white;
            border-radius: 15px;
            padding: 25px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
            transition: all 0.3s ease;
        }

        .report-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1);
        }

        .report-header {
            display: flex;
            justify-content: space-between;
            align-items: start;
            margin-bottom: 20px;
        }

        .report-icon {
            font-size: 48px;
        }

        .report-score {
            font-size: 36px;
            font-weight: bold;
            color: #667eea;
        }

        .report-info {
            margin-bottom: 15px;
        }

        .report-info-item {
            display: flex;
            justify-content: space-between;
            padding: 8px 0;
            border-bottom: 1px solid #f0f0f0;
        }

        .report-actions {
            display: flex;
            gap: 10px;
            margin-top: 20px;
        }

        .report-actions .btn {
            flex: 1;
            padding: 10px;
            font-size: 12px;
        }

        @media (max-width: 1024px) {
            .sidebar {
                width: 200px;
            }
            .main-content {
                margin-left: 200px;
            }
            .reports-grid {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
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
                <a href="${pageContext.request.contextPath}/admin/dashboard.jsp" class="menu-item">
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
                <a href="${pageContext.request.contextPath}/admin/reports" class="menu-item active">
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
                            <span class="menu-icon">🧑‍💼</span>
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
                <a href="${pageContext.request.contextPath}/login.jsp" class="menu-item">
                    <span class="menu-icon">🚪</span>
                    <span>ログアウト</span>
                </a>
            </nav>
        </div>

        <!-- メインコンテンツ -->
        <div class="main-content">
            <div class="page-header">
                <div>
                    <h1 style="font-size: 28px; margin-bottom: 5px;">📊 レポート管理</h1>
                    <p style="color: #666; font-size: 14px;">生徒の診断レポートを確認・管理します（訓練1回につき1件のレポート）</p>
                </div>
            </div>

            <!-- フィルタバー（生徒氏名／学籍番号で検索） -->
            <div class="filter-bar">
                <form method="get" action="${pageContext.request.contextPath}/admin/reports" style="display:flex; gap:10px; flex:1;">
                    <input type="text"
                           class="filter-item"
                           placeholder="🔍 生徒氏名／学籍番号で検索..."
                           id="searchInput"
                           name="keyword"
                           value="${keyword}"
                           style="flex: 1; min-width: 200px;">
                    <button class="btn btn-primary" type="submit">検索</button>
                    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/admin/reports">リセット</a>
                </form>
            </div>

            <!-- レポートカード一覧（訓練記録ベース） -->
            <div class="reports-grid">
                <c:if test="${empty records}">
                    <div style="grid-column: 1 / -1; text-align:center; color:#999; padding:40px 0;">
                        利用可能なレポートデータがありません。先に訓練記録を作成してください。
                    </div>
                </c:if>
                <c:forEach var="record" items="${records}">
                <div class="report-card">
                    <div class="report-header">
                        <div>
                            <div class="report-icon">📄</div>
                                <h3 style="margin-top: 10px; color: #333;">
                                    <c:out value="${record.studentName}"/> - 訓練診断レポート
                                </h3>
                                <div style="font-size: 13px; color:#999; margin-top:4px;">
                                    学籍番号：<c:out value="${record.studentSno}"/>
                        </div>
                    </div>
                            <div class="report-score"
                                 style="<c:out value='${record.score != null && record.score < 60 ? "color:#f5576c;" : ""}'/>">
                                <c:out value="${record.score != null ? record.score : '--'}"/>
                </div>
                    </div>
                    <div class="report-info">
                        <div class="report-info-item">
                            <span style="color: #666;">レポート番号</span>
                                <span style="font-weight: 500;">TR<c:out value="${record.id}"/></span>
                        </div>
                        <div class="report-info-item">
                            <span style="color: #666;">作成日</span>
                                <span style="font-weight: 500;"><c:out value="${record.trainingDate}"/></span>
                        </div>
                        <div class="report-info-item">
                            <span style="color: #666;">正答率</span>
                                <span style="font-weight: 500;">
                                    <c:choose>
                                        <c:when test="${record.accuracy != null}">
                                            <c:out value="${(record.accuracy * 100)}"/>%
                                        </c:when>
                                        <c:otherwise>--</c:otherwise>
                                    </c:choose>
                                </span>
                        </div>
                        <div class="report-info-item">
                            <span style="color: #666;">総合評価</span>
                                <span class="badge
                                    <c:out value='${"excellent".equals(record.level) ? " badge-success" : ""}'/>
                                    <c:out value='${"good".equals(record.level) ? " badge-success" : ""}'/>
                                    <c:out value='${"pass".equals(record.level) ? " badge-warning" : ""}'/>
                                    <c:out value='${"need_improve".equals(record.level) ? " badge-danger" : ""}'/>
                                ">
                                    <c:out value="${record.levelText}"/>
                                </span>
                </div>
                        </div>
                        <div style="padding: 15px; background: #f8f9ff; border-radius: 10px; margin-bottom: 15px;">
                            <strong style="color: #667eea;">📝 診断サマリー</strong>
                            <p style="margin-top: 8px; font-size: 14px; color: #666; line-height: 1.6; max-height:4.8em; overflow:hidden;">
                                <c:out value="${record.summary}"/>
                        </p>
                    </div>
                    <div class="report-actions">
                            <button class="btn btn-info"
                                    type="button"
                                    data-id="${record.id}"
                                    data-name="<c:out value='${record.studentName}'/>"
                                    data-score="<c:out value='${record.score}'/>"
                                    data-level="<c:out value='${record.level}'/>"
                                    data-summary="<c:out value='${record.summary}'/>"
                                    onclick="viewReport(this)">詳細を表示</button>
                            <button class="btn btn-success"
                                    type="button"
                                    data-id="${record.id}"
                                    onclick="downloadReport(this)">PDFをダウンロード</button>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </div>

    <!-- PDF出力用フォーム（訓練記録IDベース） -->
    <form id="exportForm" method="post" action="${pageContext.request.contextPath}/admin/report/export" target="_blank" style="display:none;">
        <input type="hidden" name="trainingId" id="exportTrainingId">
    </form>

    <!-- レポート詳細モーダル -->
    <div id="reportModal" class="modal">
        <div class="modal-content">
            <span class="close" onclick="closeReportModal()">&times;</span>
            <h3 id="modalTitle" style="margin-bottom: 16px;">診断レポート詳細</h3>
            <p id="modalBasic" style="margin-bottom: 10px; color:#333;"></p>
            <p id="modalSummary" style="margin-top: 8px; font-size: 14px; color: #666; line-height: 1.6;"></p>
        </div>
    </div>

    <script>
        function viewReport(button) {
            const id = button.dataset.id;
            const name = button.dataset.name;
            const score = button.dataset.score;
            const summary = button.dataset.summary || '';
            const level = button.dataset.level || '';
            let levelText = '不明';
            if (level === 'excellent') levelText = '優秀';
            else if (level === 'good') levelText = '良好';
            else if (level === 'pass') levelText = '合格';
            else if (level === 'need_improve') levelText = '要改善';

            document.getElementById('modalTitle').textContent = '診断レポート詳細 - ' + (name || '');
            document.getElementById('modalBasic').textContent =
                    'レポート番号：TR' + (id || '-') + ' ｜ 生徒：' + (name || '-') +
                    ' ｜ 総合評価：' + levelText + ' ｜ 総合得点：' + (score || '-');
            document.getElementById('modalSummary').textContent = summary || '診断サマリーはまだ登録されていません。';

            document.getElementById('reportModal').style.display = 'block';
        }

        function closeReportModal() {
            document.getElementById('reportModal').style.display = 'none';
        }

        function downloadReport(button) {
            const form = document.getElementById('exportForm');
            document.getElementById('exportTrainingId').value = button.dataset.id || '';
            form.submit();
        }

        // モーダル外クリックで閉じる
        window.addEventListener('click', function (event) {
            const modal = document.getElementById('reportModal');
            if (event.target === modal) {
                closeReportModal();
            }
        });
    </script>
</body>
</html>