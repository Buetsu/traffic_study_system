<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>保護者管理 - 交通安全学習システム</title>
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
                    <a href="${pageContext.request.contextPath}/admin/schools" class="menu-item">
                        <span class="menu-icon">🏫</span>
                        <span>学校管理</span>
                    </a>
                </c:if>
                <a href="${pageContext.request.contextPath}/admin/parents" class="menu-item active">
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
                <h1 style="margin: 0; font-size: 24px;">👪 保護者管理</h1>
                <p style="color:#777; margin-top:6px;">保護者・連絡先情報を管理し、学校との連携や連絡に活用します</p>
            </div>
            <button class="btn btn-primary" onclick="openParentModal('create')">➕ 保護者を追加</button>
        </div>

        <c:if test="${not empty successMsg}">
            <div class="message message-success">${successMsg}</div>
        </c:if>
        <c:if test="${not empty formError}">
            <div class="message message-error">${formError}</div>
        </c:if>

        <div class="card">
            <form method="get" action="${pageContext.request.contextPath}/admin/parents" style="margin-bottom: 16px; display: flex; gap: 10px;">
                <input type="text" name="keyword" placeholder="氏名で検索" value="${keyword}" class="search-input" style="flex:1;">
                <button type="submit" class="btn btn-primary">検索</button>
                <a href="${pageContext.request.contextPath}/admin/parents" class="btn btn-secondary">リセット</a>
            </form>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>姓</th>
                    <th>名</th>
                    <th>作成日時</th>
                    <th style="width:160px;">操作</th>
                </tr>
                </thead>
                <tbody>
                <c:if test="${empty parents}">
                    <tr>
                        <td colspan="5" style="text-align:center; color:#999;">保護者データがありません</td>
                    </tr>
                </c:if>
                <c:forEach var="parent" items="${parents}">
                    <tr>
                        <td>${parent.id}</td>
                        <td>${parent.firstName}</td>
                        <td>${parent.lastName}</td>
                        <td>${parent.createTime}</td>
                        <td>
                            <div class="actions">
                                <button type="button"
                                        class="btn btn-primary btn-sm"
                                        data-id="${parent.id}"
                                        data-first-name="<c:out value='${parent.firstName}'/>"
                                        data-last-name="<c:out value='${parent.lastName}'/>"
                                        onclick="openParentModalFromRow(this)">編集</button>
                                <form method="post" action="${pageContext.request.contextPath}/admin/parents" onsubmit="return confirmDelete();">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="id" value="${parent.id}">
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

<c:set var="presetParent" value="${not empty formData ? formData : editParent}"/>
<c:if test="${not empty presetParent}">
    <div id="parentPreset"
         data-mode="${not empty presetParent.id ? 'edit' : 'create'}"
         data-id="<c:out value='${presetParent.id}'/>"
         data-first-name="<c:out value='${presetParent.firstName}'/>"
         data-last-name="<c:out value='${presetParent.lastName}'/>">
    </div>
</c:if>

<!-- 保護者フォームモーダル -->
<div id="parentModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeParentModal()">&times;</span>
        <h3 id="parentModalTitle" style="margin-bottom: 20px;">保護者を追加</h3>
        <form method="post" action="${pageContext.request.contextPath}/admin/parents" id="parentForm">
            <input type="hidden" name="action" id="parentFormAction" value="create">
            <input type="hidden" name="id" id="parentId">
            <div class="form-group">
                <label>姓 *</label>
                <input type="text" name="firstName" id="parentFirstName" placeholder="姓を入力してください" required>
            </div>
            <div class="form-group">
                <label>名 *</label>
                <input type="text" name="lastName" id="parentLastName" placeholder="名を入力してください" required>
            </div>
            <div style="display:flex; gap:12px;">
                <button type="submit" class="btn btn-primary" style="flex:1;">保存</button>
                <button type="button" class="btn btn-secondary" style="flex:1;" onclick="closeParentModal()">キャンセル</button>
            </div>
        </form>
    </div>
</div>

<script>
    function confirmDelete() {
        return confirm('この保護者を削除しますか？');
    }

    const parentModal = document.getElementById('parentModal');
    const parentModalTitle = document.getElementById('parentModalTitle');
    const parentForm = document.getElementById('parentForm');
    const parentFormAction = document.getElementById('parentFormAction');
    const parentId = document.getElementById('parentId');
    const parentFirstName = document.getElementById('parentFirstName');
    const parentLastName = document.getElementById('parentLastName');

    function openParentModal(mode, preset = {}) {
        if (mode === 'edit') {
            parentModalTitle.textContent = '保護者を編集';
            parentFormAction.value = 'update';
            parentId.value = preset.id || '';
        } else {
            parentModalTitle.textContent = '保護者を追加';
            parentFormAction.value = 'create';
            parentId.value = '';
        }
        parentFirstName.value = preset.firstName || '';
        parentLastName.value = preset.lastName || '';
        parentModal.style.display = 'block';
        parentFirstName.focus();
    }

    function openParentModalFromRow(button) {
        const dataset = button.dataset;
        openParentModal('edit', {
            id: dataset.id,
            firstName: dataset.firstName,
            lastName: dataset.lastName
        });
    }

    function closeParentModal() {
        parentModal.style.display = 'none';
        parentForm.reset();
    }

    window.addEventListener('click', function(event) {
        if (event.target === parentModal) {
            closeParentModal();
        }
    });

    document.addEventListener('DOMContentLoaded', function() {
        const preset = document.getElementById('parentPreset');
        const hasFormError = ${not empty formError ? "true" : "false"};
        const hasEditPreset = ${not empty editParent ? "true" : "false"};
        if (preset && (hasFormError || hasEditPreset)) {
            openParentModal(preset.dataset.mode || 'create', {
                id: preset.dataset.id,
                firstName: preset.dataset.firstName,
                lastName: preset.dataset.lastName
            });
        } else if (hasFormError && !preset) {
            openParentModal('create');
        }
    });
</script>
</body>
</html>