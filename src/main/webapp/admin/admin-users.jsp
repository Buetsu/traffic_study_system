<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>管理者管理 - 交通安全学習システム</title>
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
        .form-group input, .form-group select {
            width: 100%;
            padding: 10px 14px;
            border: 1px solid #dcdfe6;
            border-radius: 8px;
            font-size: 14px;
        }
        .badge {
            padding: 4px 10px;
            border-radius: 999px;
            font-size: 12px;
        }
        .badge-primary { background: #e8eafd; color: #4c51bf; }
        .badge-secondary { background: #fef3c7; color: #b45309; }
        .message {
            padding: 12px 16px;
            border-radius: 8px;
            margin-bottom: 16px;
        }
        .message-success { background: #ecfdf3; color: #047857; border: 1px solid #6ee7b7; }
        .message-error { background: #fef2f2; color: #b91c1c; border: 1px solid #fecaca; }
        .actions { display: flex; gap: 8px; }
        .menu-section-title {
            padding: 10px 24px;
            font-size: 12px;
            color: #999;
            letter-spacing: 1px;
        }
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
                <span>システムホーム</span>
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
                    <a href="${pageContext.request.contextPath}/admin/users" class="menu-item active">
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
            <div>
                <h1 style="margin: 0; font-size: 24px;">🧑‍💼 管理者管理</h1>
                <p style="color:#777; margin-top:6px;">管理者アカウント情報の管理</p>
            </div>
            <button class="btn btn-primary" onclick="openAdminModal('create')">➕ 管理者を追加</button>
        </div>

        <c:if test="${not empty successMsg}">
            <div class="message message-success">${successMsg}</div>
        </c:if>
        <c:if test="${not empty formError}">
            <div class="message message-error">${formError}</div>
        </c:if>

        <div class="card">
            <form method="get" action="${pageContext.request.contextPath}/admin/users" style="margin-bottom: 16px; display: flex; gap: 10px;">
                <input type="text" name="keyword" placeholder="ユーザー名で検索" value="${keyword}" class="search-input" style="flex:1;">
                <button type="submit" class="btn btn-primary">検索</button>
                <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-secondary">リセット</a>
            </form>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>ユーザー名</th>
                    <th>所属学校</th>
                    <th>種類</th>
                    <th>作成日時</th>
                    <th style="width:180px;">操作</th>
                </tr>
                </thead>
                <tbody>
                <c:if test="${empty adminUsers}">
                    <tr>
                        <td colspan="6" style="text-align: center; color:#999;">管理者データがありません</td>
                    </tr>
                </c:if>
                <c:forEach var="admin" items="${adminUsers}">
                    <tr>
                        <td>${admin.id}</td>
                        <td>${admin.userName}</td>
                        <td><c:out value="${empty admin.schoolName ? '未紐付け' : admin.schoolName}"/></td>
                        <td>
                            <c:choose>
                                <c:when test="${admin.type == 0}">
                                    <span class="badge badge-secondary">開発者</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="badge badge-primary">一般管理者</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>${admin.createTime}</td>
                        <td>
                            <div class="actions">
                                <button type="button"
                                        class="btn btn-primary btn-sm"
                                        data-id="${admin.id}"
                                        data-username="<c:out value='${admin.userName}'/>"
                                        data-school-id="<c:out value='${admin.schoolId}' default=''/>"
                                        data-type="<c:out value='${admin.type}'/>"
                                        onclick="openAdminModalFromRow(this)">編集</button>
                                <form method="post" action="${pageContext.request.contextPath}/admin/users" onsubmit="return confirmDelete();">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="id" value="${admin.id}">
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

<!-- 初期表示用データ（入力値の再表示に利用） -->
<c:set var="presetAdmin" value="${not empty formData ? formData : editAdmin}"/>
<c:if test="${not empty presetAdmin}">
    <div id="adminPreset"
         data-mode="${not empty presetAdmin.id ? 'edit' : 'create'}"
         data-id="<c:out value='${presetAdmin.id}'/>"
         data-username="<c:out value='${presetAdmin.userName}'/>"
         data-school-id="<c:out value='${presetAdmin.schoolId}' default=''/>"
         data-type="<c:out value='${presetAdmin.type}' default='1'/>">
    </div>
</c:if>

<!-- 管理者フォームモーダル -->
<div id="adminModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeAdminModal()">&times;</span>
        <h3 id="adminModalTitle" style="margin-bottom: 20px;">管理者を追加</h3>
        <form method="post" action="${pageContext.request.contextPath}/admin/users" id="adminForm">
            <input type="hidden" name="action" id="adminFormAction" value="create">
            <input type="hidden" name="id" id="adminId">
            <div class="form-group">
                <label>ユーザー名 *</label>
                <input type="text" name="userName" id="adminUserName" placeholder="ユーザー名を入力してください" required>
            </div>
            <div class="form-group">
                <label id="adminPasswordLabel">パスワード *</label>
                <input type="password" name="password" id="adminPassword" placeholder="パスワードを入力してください" required>
                <small id="adminPasswordHint" style="color:#777;"></small>
            </div>
            <div class="form-group">
                <label>所属学校</label>
                <select name="schoolId" id="adminSchoolId">
                    <option value="">学校を選択してください</option>
                    <c:forEach var="school" items="${schools}">
                        <option value="${school.id}">${school.schoolName}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label>種類</label>
                <select name="type" id="adminType">
                    <option value="1">一般管理者</option>
                    <option value="0">開発者</option>
                </select>
            </div>
            <div style="display: flex; gap: 12px;">
                <button type="submit" class="btn btn-primary" style="flex:1;">保存</button>
                <button type="button" class="btn btn-secondary" style="flex:1;" onclick="closeAdminModal()">キャンセル</button>
            </div>
        </form>
    </div>
</div>

<script>
    function confirmDelete() {
        return confirm('この管理者を削除しますか？');
    }

    const adminModal = document.getElementById('adminModal');
    const adminForm = document.getElementById('adminForm');
    const adminFormAction = document.getElementById('adminFormAction');
    const adminId = document.getElementById('adminId');
    const adminUserName = document.getElementById('adminUserName');
    const adminPassword = document.getElementById('adminPassword');
    const adminPasswordLabel = document.getElementById('adminPasswordLabel');
    const adminPasswordHint = document.getElementById('adminPasswordHint');
    const adminSchoolId = document.getElementById('adminSchoolId');
    const adminType = document.getElementById('adminType');
    const adminModalTitle = document.getElementById('adminModalTitle');

    function openAdminModal(mode, preset = {}) {
        if (mode === 'edit') {
            adminModalTitle.textContent = '管理者を編集';
            adminFormAction.value = 'update';
            adminId.value = preset.id || '';
            adminPassword.required = false;
            adminPassword.value = '';
            adminPassword.placeholder = '変更しない場合は空欄のままにしてください';
            adminPasswordLabel.textContent = 'パスワード（空欄は変更なし）';
            adminPasswordHint.textContent = '';
        } else {
            adminModalTitle.textContent = '管理者を追加';
            adminFormAction.value = 'create';
            adminId.value = '';
            adminPassword.required = true;
            adminPassword.value = '';
            adminPassword.placeholder = 'パスワードを入力してください';
            adminPasswordLabel.textContent = 'パスワード *';
            adminPasswordHint.textContent = '';
        }

        adminUserName.value = preset.username || '';
        adminSchoolId.value = preset.schoolId || '';
        adminType.value = preset.type != null && preset.type !== '' ? preset.type : '1';
        adminModal.style.display = 'block';
        adminUserName.focus();
    }

    function openAdminModalFromRow(button) {
        const dataset = button.dataset;
        openAdminModal('edit', {
            id: dataset.id,
            username: dataset.username,
            schoolId: dataset.schoolId,
            type: dataset.type
        });
    }

    function closeAdminModal() {
        adminModal.style.display = 'none';
        adminForm.reset();
        adminSchoolId.value = '';
        adminType.value = '1';
    }

    window.onclick = function(event) {
        if (event.target === adminModal) {
            closeAdminModal();
        }
    };

    document.addEventListener('DOMContentLoaded', function() {
        const preset = document.getElementById('adminPreset');
        const hasFormError = ${not empty formError ? "true" : "false"};
        const hasEditPreset = ${not empty editAdmin ? "true" : "false"};
        if (preset && (hasFormError || hasEditPreset)) {
            openAdminModal(preset.dataset.mode || 'create', {
                id: preset.dataset.id,
                username: preset.dataset.username,
                schoolId: preset.dataset.schoolId,
                type: preset.dataset.type
            });
        } else if (hasFormError && !preset) {
            openAdminModal('create');
        }
    });
</script>
</body>
</html>