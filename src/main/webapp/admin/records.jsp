<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>訓練記録管理 - 交通安全学習システム</title>
    <link rel="stylesheet" href="../css/common.css">
    <style>
        body { background: #f5f6fa; }
        .admin-layout { display: flex; min-height: 100vh; }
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
        .sidebar-logo { font-size: 48px; margin-bottom: 10px; }
        .sidebar-title { font-size: 18px; font-weight: bold; color: #667eea; }
        .sidebar-menu { padding: 20px 0; }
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
        .menu-item.active { background: #667eea; color: white; }
        .menu-section-title {
            padding: 10px 25px;
            font-size: 12px;
            color: #999;
            letter-spacing: 1px;
        }
        .menu-icon { font-size: 20px; }
        .main-content { flex: 1; margin-left: 250px; padding: 30px; }
        .page-header {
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
        .filter-input {
            padding: 12px 20px;
            border: 2px solid #e0e0e0;
            border-radius: 25px;
            font-size: 14px;
        }
        .records-table {
            background: white;
            border-radius: 15px;
            padding: 25px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
        }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 12px 10px; border-bottom: 1px solid #f1f1f5; text-align: left; }
        th { color: #666; font-weight: 500; }
        .message { padding: 12px 16px; border-radius: 8px; margin-bottom: 16px; }
        .message-success { background: #ecfdf3; color: #047857; border: 1px solid #6ee7b7; }
        .message-error { background: #fef2f2; color: #b91c1c; border: 1px solid #fecaca; }
        .actions { display: flex; gap: 8px; }
        .modal-content div.info-row { margin-bottom: 12px; }
        .info-label { color: #666; font-size: 14px; display: inline-block; width: 90px; }
    </style>
</head>
<body>
<c:set var="userType" value="${sessionScope.userType}" />
<c:if test="${empty userType && not empty sessionScope.adminUser}">
    <c:set var="userType" value="${sessionScope.adminUser.type}" />
</c:if>
<div class="admin-layout">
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
            <a href="${pageContext.request.contextPath}/admin/records" class="menu-item active">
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

    <div class="main-content">
        <div class="page-header">
            <h1 style="font-size: 28px; margin-bottom: 5px;">📝 訓練記録管理</h1>
            <p style="color: #666; font-size: 14px;">生徒の訓練結果を確認し、検索や削除を行います</p>
        </div>

        <c:if test="${not empty successMsg}">
            <div class="message message-success">${successMsg}</div>
        </c:if>
        <c:if test="${not empty formError}">
            <div class="message message-error">${formError}</div>
        </c:if>

        <div class="card">
            <form method="get" action="${pageContext.request.contextPath}/admin/records" style="margin-bottom:16px; display:flex; gap:10px; flex-wrap: wrap;">
                <input type="text" name="keyword" placeholder="学籍番号・氏名・学校名で検索" value="${keyword}" class="filter-input" style="flex:1; min-width:200px;">
                <button type="submit" class="btn btn-primary">検索</button>
                <a href="${pageContext.request.contextPath}/admin/records" class="btn btn-secondary">リセット</a>
            </form>

            <table>
                <thead>
                <tr>
                    <th>記録ID</th>
                    <th>学籍番号</th>
                    <th>生徒氏名</th>
                    <th>学校</th>
                    <th>訓練日</th>
                    <th>所要時間(秒)</th>
                    <th>設問数</th>
                    <th>正解数</th>
                    <th>正答率</th>
                    <th>得点</th>
                    <th style="width:180px;">操作</th>
                </tr>
                </thead>
                <tbody>
                <c:if test="${empty records}">
                    <tr>
                        <td colspan="11" style="text-align:center; color:#999;">訓練記録がありません</td>
                    </tr>
                </c:if>
                <c:forEach var="record" items="${records}">
                    <tr>
                        <td>${record.id}</td>
                        <td>${record.studentSno}</td>
                        <td>${record.studentFirstName}${record.studentLastName}</td>
                        <td><c:out value="${empty record.schoolName ? '未紐付け' : record.schoolName}"/></td>
                        <td>${record.trainingDate}</td>
                        <td><c:out value="${record.trainingDuration != null ? record.trainingDuration : '--'}"/></td>
                        <td><c:out value="${record.itemNum != null ? record.itemNum : '--'}"/></td>
                        <td><c:out value="${record.correctCount != null ? record.correctCount : 0}"/></td>
                        <td>
                            <c:choose>
                                <c:when test="${record.accuracy != null}">
                                    <fmt:formatNumber value="${record.accuracy * 100}" pattern="0.##"/>%
                                </c:when>
                                <c:otherwise>--</c:otherwise>
                            </c:choose>
                        </td>
                        <td><c:out value="${record.score != null ? record.score : '--'}"/></td>
                        <td>
                            <div class="actions">
                                <button type="button"
                                        class="btn btn-info btn-sm"
                                        data-id="${record.id}"
                                        data-sno="${record.studentSno}"
                                        data-name="${record.studentFirstName}${record.studentLastName}"
                                        data-school="<c:out value='${record.schoolName}'/>"
                                        data-class="${record.className}"
                                        data-date="${record.trainingDate}"
                                        data-duration="${record.trainingDuration != null ? record.trainingDuration : ''}"
                                        data-item-num="${record.itemNum != null ? record.itemNum : ''}"
                                        data-answered="${record.answeredCount != null ? record.answeredCount : 0}"
                                        data-correct="${record.correctCount != null ? record.correctCount : 0}"
                                        data-accuracy="<c:out value='${record.accuracy != null ? record.accuracy * 100 : ""}'/>"
                                        data-score="${record.score != null ? record.score : ''}"
                                        data-create="${record.createTime}"
                                        onclick="openRecordModal(this)">詳細</button>
                                <form method="post" action="${pageContext.request.contextPath}/admin/records" onsubmit="return confirmDelete();">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="id" value="${record.id}">
                                    <button type="submit" class="btn btn-danger btn-sm">削除</button>
                                </form>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

<div id="recordModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeRecordModal()">&times;</span>
        <h3 style="margin-bottom: 20px;">訓練記録の詳細</h3>
        <div class="info-row"><span class="info-label">記録ID：</span><span id="detailId"></span></div>
        <div class="info-row"><span class="info-label">学籍番号：</span><span id="detailSno"></span></div>
        <div class="info-row"><span class="info-label">生徒氏名：</span><span id="detailName"></span></div>
        <div class="info-row"><span class="info-label">クラス：</span><span id="detailClass"></span></div>
        <div class="info-row"><span class="info-label">学校：</span><span id="detailSchool"></span></div>
        <div class="info-row"><span class="info-label">訓練日：</span><span id="detailDate"></span></div>
        <div class="info-row"><span class="info-label">訓練時間：</span><span id="detailDuration"></span></div>
        <div class="info-row"><span class="info-label">設問数：</span><span id="detailItemNum"></span></div>
        <div class="info-row"><span class="info-label">解答数：</span><span id="detailAnswered"></span></div>
        <div class="info-row"><span class="info-label">正解数：</span><span id="detailCorrect"></span></div>
        <div class="info-row"><span class="info-label">正答率：</span><span id="detailAccuracy"></span></div>
        <div class="info-row"><span class="info-label">得点：</span><span id="detailScore"></span></div>
        <div class="info-row"><span class="info-label">作成日時：</span><span id="detailCreate"></span></div>
    </div>
</div>

<script>
    function confirmDelete() {
        return confirm('この訓練記録を削除しますか？削除すると元に戻せません。');
    }

    const recordModal = document.getElementById('recordModal');
    const detailFields = {
        id: document.getElementById('detailId'),
        sno: document.getElementById('detailSno'),
        name: document.getElementById('detailName'),
        school: document.getElementById('detailSchool'),
        clazz: document.getElementById('detailClass'),
        date: document.getElementById('detailDate'),
        duration: document.getElementById('detailDuration'),
        itemNum: document.getElementById('detailItemNum'),
        answered: document.getElementById('detailAnswered'),
        correct: document.getElementById('detailCorrect'),
        accuracy: document.getElementById('detailAccuracy'),
        score: document.getElementById('detailScore'),
        create: document.getElementById('detailCreate')
    };

    function openRecordModal(button) {
        const dataset = button.dataset;
        detailFields.id.textContent = dataset.id || '--';
        detailFields.sno.textContent = dataset.sno || '--';
        detailFields.name.textContent = dataset.name || '--';
        detailFields.school.textContent = dataset.school || '未紐付け';
        detailFields.clazz.textContent = dataset.class || '--';
        detailFields.date.textContent = dataset.date || '--';
        detailFields.duration.textContent = dataset.duration || '--';
        detailFields.itemNum.textContent = dataset.itemNum || '--';
        detailFields.answered.textContent = dataset.answered || '0';
        detailFields.correct.textContent = dataset.correct || '0';
        detailFields.accuracy.textContent = dataset.accuracy ? dataset.accuracy + '%' : '--';
        detailFields.score.textContent = dataset.score || '--';
        detailFields.create.textContent = dataset.create || '--';
        recordModal.style.display = 'block';
    }

    function closeRecordModal() {
        recordModal.style.display = 'none';
    }

    window.addEventListener('click', (event) => {
        if (event.target === recordModal) {
            closeRecordModal();
        }
    });
</script>
</body>
</html>