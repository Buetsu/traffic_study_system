<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>訓練記録 - 保護者向け</title>
    <link rel="stylesheet" href="../css/common.css">
    <style>
        body {
            background: #f5f6fa;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 30px 20px;
        }

        .top-bar {
            display:flex;
            justify-content:space-between;
            align-items:center;
            margin-bottom:24px;
        }

        .top-title {
            font-size:24px;
            font-weight:bold;
            color:#333;
        }

        .nav-links a {
            margin-left:16px;
            text-decoration:none;
            color:#666;
            font-size:14px;
        }

        .nav-links a.active {
            color:#667eea;
            font-weight:bold;
        }

        .card {
            background:white;
            border-radius:10px;
            padding:20px;
            box-shadow:0 2px 8px rgba(0,0,0,.05);
        }

        .page-header h3 {
            margin:0;
        }

        .page-header p {
            margin:4px 0 0;
            color:#777;
            font-size:13px;
        }

        table {
            width:100%;
            border-collapse:collapse;
            margin-top:10px;
        }

        th, td {
            padding:10px 12px;
            border-bottom:1px solid #f0f0f0;
            font-size:14px;
        }

        th {
            background:#fafafa;
            color:#666;
            text-align:left;
        }

        .actions {
            display:flex;
            gap:8px;
        }

        .modal {
            display:none;
            position:fixed;
            z-index:999;
            left:0;
            top:0;
            width:100%;
            height:100%;
            background:rgba(0,0,0,.4);
        }

        .modal-content {
            background:#fff;
            margin:8% auto;
            padding:20px 24px;
            border-radius:10px;
            width:420px;
        }

        .close {
            float:right;
            font-size:24px;
            cursor:pointer;
            color:#aaa;
        }

        .close:hover {
            color:#000;
        }

        .info-row {
            display:flex;
            margin-bottom:8px;
            font-size:14px;
        }

        .info-label {
            width:90px;
            color:#666;
        }

        .info-value {
            flex:1;
            color:#333;
        }

    </style>
</head>
<body>
<div class="container">
    <div class="top-bar">
        <div class="top-title">📝 子どもの訓練記録</div>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/parent/dashboard">学習概要</a>
            <a href="${pageContext.request.contextPath}/parent/students">私の子ども</a>
            <a href="${pageContext.request.contextPath}/parent/records" class="active">訓練記録</a>
            <a href="${pageContext.request.contextPath}/login.jsp">ログアウト</a>
        </div>
    </div>

    <div class="card">
        <div class="page-header">
            <div>
                <h3>訓練記録一覧</h3>
                <p>現在の保護者名義のお子さまの訓練記録のみ表示され、詳細確認やPDFダウンロードが可能です</p>
            </div>
        </div>

        <form method="get" action="${pageContext.request.contextPath}/parent/records" style="margin-bottom:12px; display:flex; gap:10px;">
            <input type="text" name="keyword" value="${keyword}" placeholder="学籍番号／氏名で検索" style="flex:1; padding:8px 10px; border-radius:6px; border:1px solid #dcdfe6;">
            <button type="submit" class="btn btn-primary">検索</button>
            <a href="${pageContext.request.contextPath}/parent/records" class="btn btn-secondary">リセット</a>
        </form>

        <table>
            <thead>
            <tr>
                <th>記録ID</th>
                <th>学籍番号</th>
                <th>学生氏名</th>
                <th>訓練日</th>
                <th>時間（秒）</th>
                <th>問題数</th>
                <th>正答率</th>
                <th>スコア</th>
                <th style="width:180px;">操作</th>
            </tr>
            </thead>
            <tbody>
            <c:if test="${empty records}">
                <tr>
                    <td colspan="9" style="text-align:center;color:#999;">訓練記録はありません</td>
                </tr>
            </c:if>
            <c:forEach var="r" items="${records}">
                <tr>
                    <td>${r.id}</td>
                    <td>${r.studentSno}</td>
                    <td>${r.studentFirstName}${r.studentLastName}</td>
                    <td>${r.trainingDate}</td>
                    <td><c:out value="${r.trainingDuration != null ? r.trainingDuration : '--'}"/></td>
                    <td><c:out value="${r.itemNum != null ? r.itemNum : '--'}"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${r.accuracy != null}">
                                <c:out value="${(r.accuracy * 100)}"/>%
                            </c:when>
                            <c:otherwise>--</c:otherwise>
                        </c:choose>
                    </td>
                    <td><c:out value="${r.score != null ? r.score : '--'}"/></td>
                    <td>
                        <div class="actions">
                            <button type="button"
                                    class="btn btn-info btn-sm"
                                    data-id="${r.id}"
                                    data-sno="${r.studentSno}"
                                    data-name="${r.studentFirstName}${r.studentLastName}"
                                    data-date="${r.trainingDate}"
                                    data-duration="${r.trainingDuration != null ? r.trainingDuration : ''}"
                                    data-item-num="${r.itemNum != null ? r.itemNum : ''}"
                                    data-correct="${r.correctCount != null ? r.correctCount : 0}"
                                    data-accuracy="<c:out value='${r.accuracy != null ? r.accuracy * 100 : \"\"}'/>"
                                    data-score="${r.score != null ? r.score : ''}"
                                    onclick="openDetailModal(this)">詳細</button>
                            <button type="button"
                                    class="btn btn-success btn-sm"
                                    onclick="downloadReport(${r.id})">レポートをダウンロード</button>
                        </div>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<!-- 詳細モーダル -->
<div id="recordModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeDetailModal()">&times;</span>
        <h3 style="margin-bottom:16px;">訓練記録の詳細</h3>
        <div class="info-row"><span class="info-label">記録ID：</span><span class="info-value" id="dId"></span></div>
        <div class="info-row"><span class="info-label">学籍番号：</span><span class="info-value" id="dSno"></span></div>
        <div class="info-row"><span class="info-label">学生：</span><span class="info-value" id="dName"></span></div>
        <div class="info-row"><span class="info-label">日付：</span><span class="info-value" id="dDate"></span></div>
        <div class="info-row"><span class="info-label">時間：</span><span class="info-value" id="dDuration"></span></div>
        <div class="info-row"><span class="info-label">問題数：</span><span class="info-value" id="dItemNum"></span></div>
        <div class="info-row"><span class="info-label">正答数：</span><span class="info-value" id="dCorrect"></span></div>
        <div class="info-row"><span class="info-label">正答率：</span><span class="info-value" id="dAccuracy"></span></div>
        <div class="info-row"><span class="info-label">スコア：</span><span class="info-value" id="dScore"></span></div>
    </div>
</div>

<!-- PDF 出力フォーム（サーバ側のエクスポートServletを再利用） -->
<form id="exportForm" method="post" action="${pageContext.request.contextPath}/admin/report/export" target="_blank" style="display:none;">
    <input type="hidden" name="trainingId" id="exportTrainingId">
    <!-- その他の項目はサーバ側で取得 -->
</form>

<script>
    function openDetailModal(btn) {
        const d = btn.dataset;
        document.getElementById('dId').textContent = d.id || '--';
        document.getElementById('dSno').textContent = d.sno || '--';
        document.getElementById('dName').textContent = d.name || '--';
        document.getElementById('dDate').textContent = d.date || '--';
        document.getElementById('dDuration').textContent = d.duration ? d.duration + ' 秒' : '--';
        document.getElementById('dItemNum').textContent = d.itemNum || '--';
        document.getElementById('dCorrect').textContent = d.correct || '0';
        document.getElementById('dAccuracy').textContent = d.accuracy ? d.accuracy + '%' : '--';
        document.getElementById('dScore').textContent = d.score || '--';
        document.getElementById('recordModal').style.display = 'block';
    }

    function closeDetailModal() {
        document.getElementById('recordModal').style.display = 'none';
    }

    window.addEventListener('click', function (e) {
        const modal = document.getElementById('recordModal');
        if (e.target === modal) {
            closeDetailModal();
        }
    });

    function downloadReport(id) {
        const form = document.getElementById('exportForm');
        document.getElementById('exportTrainingId').value = id;
        form.submit();
    }
</script>
</body>
</html>