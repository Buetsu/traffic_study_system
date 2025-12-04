<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>学校管理 - 交通安全学習システム</title>
    <link rel="stylesheet" href="../css/common.css">
    <style>
        body { background: #f5f6fa; }
        .admin-layout { display: flex; min-height: 100vh; }
        .sidebar {
            width: 250px;
            background: #fff;
            box-shadow: 2px 0 10px rgba(0,0,0,.05);
            position: fixed;
            height: 100vh;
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
        .main-content { flex: 1; margin-left: 250px; padding: 30px; }
        .page-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            background: #fff;
            border-radius: 12px;
            padding: 20px 28px;
            margin-bottom: 24px;
            box-shadow: 0 4px 18px rgba(0,0,0,.04);
        }
        .card {
            background: #fff;
            border-radius: 12px;
            box-shadow: 0 4px 18px rgba(0,0,0,.04);
            padding: 24px;
            margin-bottom: 24px;
        }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 12px 10px; border-bottom: 1px solid #f1f1f5; text-align: left; }
        th { color: #666; font-weight: 500; }
        .flex-row { display: flex; gap: 24px; align-items: flex-start; }
        .flex-2 { flex: 2; }
        .flex-1 { flex: 1; }
        .form-group { margin-bottom: 16px; }
        .form-group label { display: block; margin-bottom: 6px; color: #555; }
        .form-group input, .form-group textarea {
            width: 100%;
            padding: 10px 14px;
            border: 1px solid #dcdfe6;
            border-radius: 8px;
            font-size: 14px;
        }
        .form-group textarea {
            resize: vertical;
            min-height: 96px;
        }
        .message {
            padding: 12px 16px;
            border-radius: 8px;
            margin-bottom: 16px;
        }
        .message-success { background: #ecfdf3; color: #047857; border: 1px solid #6ee7b7; }
        .message-error { background: #fef2f2; color: #b91c1c; border: 1px solid #fecaca; }
        .actions { display: flex; gap: 8px; }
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
                        <span class="menu-icon">🧑‍💼</span>
                        <span>管理者管理</span>
                    </a>
                    <a href="${pageContext.request.contextPath}/admin/schools" class="menu-item active">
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
            <div>
                <h1 style="margin: 0; font-size: 24px;">🏫 学校管理</h1>
                <p style="color:#777; margin-top:6px;">連携している学校や教室の情報を管理します</p>
            </div>
            <button class="btn btn-primary" onclick="openSchoolModal('create')">➕ 学校を追加</button>
        </div>

        <c:if test="${not empty successMsg}">
            <div class="message message-success">${successMsg}</div>
        </c:if>
        <c:if test="${not empty formError}">
            <div class="message message-error">${formError}</div>
        </c:if>

        <div class="card">
            <form method="get" action="${pageContext.request.contextPath}/admin/schools" style="margin-bottom: 16px; display: flex; gap: 10px;">
                <input type="text" name="keyword" placeholder="学校名または学校コードで検索" value="${keyword}" class="search-input" style="flex:1;">
                <button type="submit" class="btn btn-primary">検索</button>
                <a href="${pageContext.request.contextPath}/admin/schools" class="btn btn-secondary">リセット</a>
            </form>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>学校名</th>
                    <th>学校コード</th>
                    <th>概要</th>
                    <th>作成日時</th>
                    <th style="width:150px;">操作</th>
                </tr>
                </thead>
                <tbody>
                <c:if test="${empty schools}">
                    <tr>
                        <td colspan="6" style="text-align: center; color:#999;">学校データがありません</td>
                    </tr>
                </c:if>
                <c:forEach var="school" items="${schools}">
                    <tr>
                        <td>${school.id}</td>
                        <td>${school.schoolName}</td>
                        <td><c:out value="${empty school.schoolCode ? '-' : school.schoolCode}"/></td>
                        <td><c:out value="${empty school.description ? '-' : school.description}"/></td>
                        <td>${school.createTime}</td>
                        <td>
                            <div class="actions">
                                <button type="button"
                                        class="btn btn-primary btn-sm"
                                        data-id="${school.id}"
                                        data-name="<c:out value='${school.schoolName}'/>"
                                        data-code="<c:out value='${school.schoolCode}'/>"
                                        data-description="<c:out value='${school.description}'/>"
                                        onclick="openSchoolModalFromRow(this)">編集</button>
                                <form method="post" action="${pageContext.request.contextPath}/admin/schools" onsubmit="return confirmDelete();">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="id" value="${school.id}">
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

<c:set var="presetSchool" value="${not empty formData ? formData : editSchool}"/>
<c:if test="${not empty presetSchool}">
    <div id="schoolPreset"
         data-mode="${not empty presetSchool.id ? 'edit' : 'create'}"
         data-id="<c:out value='${presetSchool.id}'/>"
         data-name="<c:out value='${presetSchool.schoolName}'/>"
         data-code="<c:out value='${presetSchool.schoolCode}'/>"
         data-description="<c:out value='${presetSchool.description}'/>">
    </div>
</c:if>

<div id="schoolModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeSchoolModal()">&times;</span>
        <h3 id="schoolModalTitle" style="margin-bottom: 20px;">学校を追加</h3>
        <form method="post" action="${pageContext.request.contextPath}/admin/schools" id="schoolForm">
            <input type="hidden" name="action" id="schoolFormAction" value="create">
            <input type="hidden" name="id" id="schoolId">
            <div class="form-group">
                <label>学校名 *</label>
                <input type="text" name="schoolName" id="schoolName" placeholder="学校名を入力してください" required>
            </div>
            <div class="form-group">
                <label>学校コード</label>
                <input type="text" name="schoolCode" id="schoolCode" placeholder="管理者／生徒との紐付けに使用します">
            </div>
            <div class="form-group">
                <label>学校概要</label>
                <textarea name="description" id="schoolDescription" placeholder="学校の特徴や対象範囲を簡単に記載してください"></textarea>
            </div>
            <div style="display: flex; gap: 12px;">
                <button type="submit" class="btn btn-primary" style="flex:1;">保存</button>
                <button type="button" class="btn btn-secondary" style="flex:1;" onclick="closeSchoolModal()">キャンセル</button>
            </div>
        </form>
    </div>
</div>

<script>
    function confirmDelete() {
        return confirm('この学校を削除しますか？');
    }

    const schoolModal = document.getElementById('schoolModal');
    const schoolModalTitle = document.getElementById('schoolModalTitle');
    const schoolForm = document.getElementById('schoolForm');
    const schoolFormAction = document.getElementById('schoolFormAction');
    const schoolId = document.getElementById('schoolId');
    const schoolName = document.getElementById('schoolName');
    const schoolCode = document.getElementById('schoolCode');
    const schoolDescription = document.getElementById('schoolDescription');

    function openSchoolModal(mode, preset = {}) {
        if (mode === 'edit') {
            schoolModalTitle.textContent = '学校を編集';
            schoolFormAction.value = 'update';
            schoolId.value = preset.id || '';
        } else {
            schoolModalTitle.textContent = '学校を追加';
            schoolFormAction.value = 'create';
            schoolId.value = '';
        }
        schoolName.value = preset.name || '';
        schoolCode.value = preset.code || '';
        schoolDescription.value = preset.description || '';
        schoolModal.style.display = 'block';
        schoolName.focus();
    }

    function openSchoolModalFromRow(button) {
        const dataset = button.dataset;
        openSchoolModal('edit', {
            id: dataset.id,
            name: dataset.name,
            code: dataset.code,
            description: dataset.description
        });
    }

    function closeSchoolModal() {
        schoolModal.style.display = 'none';
        schoolForm.reset();
    }

    window.addEventListener('click', function (event) {
        if (event.target === schoolModal) {
            closeSchoolModal();
        }
    });

    document.addEventListener('DOMContentLoaded', function() {
        const preset = document.getElementById('schoolPreset');
        const hasFormError = ${not empty formError ? "true" : "false"};
        const hasEditPreset = ${not empty editSchool ? "true" : "false"};
        if (preset && (hasFormError || hasEditPreset)) {
            openSchoolModal(preset.dataset.mode || 'create', {
                id: preset.dataset.id,
                name: preset.dataset.name,
                code: preset.dataset.code,
                description: preset.dataset.description
            });
        } else if (hasFormError && !preset) {
            openSchoolModal('create');
        }
    });
</script>
</body>
</html>