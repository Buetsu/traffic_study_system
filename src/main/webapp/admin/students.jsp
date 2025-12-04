<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>生徒管理 - 交通安全学習システム</title>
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
            display: flex;
            justify-content: space-between;
            align-items: center;
            background: white;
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
        .message { padding: 12px 16px; border-radius: 8px; margin-bottom: 16px; }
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
            <a href="${pageContext.request.contextPath}/admin/students" class="menu-item active">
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
                <h1 style="margin: 0; font-size: 24px;">👨‍🎓 生徒管理</h1>
                <p style="color:#777; margin-top:6px;">生徒の基本情報と関連情報を管理します</p>
            </div>
            <button class="btn btn-primary" onclick="openStudentModal('create')">➕ 生徒を追加</button>
        </div>

        <c:if test="${not empty successMsg}">
            <div class="message message-success">${successMsg}</div>
        </c:if>
        <c:if test="${not empty formError}">
            <div class="message message-error">${formError}</div>
        </c:if>

        <div class="card">
            <form method="get" action="${pageContext.request.contextPath}/admin/students"
                  style="margin-bottom:16px; display:flex; gap:10px;">
                <input type="text"
                       name="keyword"
                       placeholder="学籍番号／氏名／学校で検索"
                       value="${keyword}"
                       class="search-input"
                       style="flex:1;">
                <button type="submit" class="btn btn-primary">検索</button>
                <a href="${pageContext.request.contextPath}/admin/students" class="btn btn-secondary">リセット</a>
            </form>

            <table>
                <thead>
                <tr>
                    <th>学籍番号</th>
                    <th>氏名</th>
                    <th>性別</th>
                    <th>学年・クラス</th>
                    <th>学校</th>
                    <th>保護者</th>
                    <th>訓練回数</th>
                    <th>平均スコア</th>
                    <th>ステータス</th>
                    <th style="width:190px;">操作</th>
                </tr>
                </thead>
                <tbody>
                <c:if test="${empty students}">
                    <tr>
                        <td colspan="10" style="text-align:center; color:#999;">生徒データがありません</td>
                    </tr>
                </c:if>
                <c:forEach var="student" items="${students}">
                    <tr>
                        <td>${student.sno}</td>
                        <td>${student.firstName}${student.lastName}</td>
                        <td><c:out value="${student.gender ? '女' : '男'}"/></td>
                        <td>${student.className}</td>
                        <td><c:out value="${empty student.schoolName ? '未設定' : student.schoolName}"/></td>
                        <td><c:out value="${empty student.parentName ? '未設定' : student.parentName}"/></td>
                        <td>${student.trainingCount != null ? student.trainingCount : 0}</td>
                        <td><c:out value="${student.avgScore != null ? student.avgScore : '--'}"/></td>
                        <td>
                            <c:choose>
                                <c:when test="${student.status}">
                                    <span class="badge badge-success">有効</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="badge badge-danger">無効</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <div class="actions">
                                <button type="button"
                                        class="btn btn-primary btn-sm"
                                        data-id="${student.id}"
                                        data-sno="${student.sno}"
                                        data-first-name="${student.firstName}"
                                        data-last-name="${student.lastName}"
                                        data-gender="${student.gender ? '1' : '0'}"
                                        data-class-name="${student.className}"
                                        data-school-id="${student.schoolId}"
                                        data-parent-id="${student.parentId}"
                                        data-status="${student.status ? '1' : '0'}"
                                        onclick="openStudentModalFromRow(this)">編集</button>
                                <form method="post"
                                      action="${pageContext.request.contextPath}/admin/students"
                                      onsubmit="return confirmDelete();">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="id" value="${student.id}">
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

<c:set var="formModel" value="${not empty formData ? formData : editStudent}"/>
<c:if test="${not empty formModel}">
    <div id="studentPreset"
         data-mode="${not empty formModel.id ? 'edit' : 'create'}"
         data-id="<c:out value='${formModel.id}'/>"
         data-sno="<c:out value='${formModel.sno}'/>"
         data-first-name="<c:out value='${formModel.firstName}'/>"
         data-last-name="<c:out value='${formModel.lastName}'/>"
         data-gender="<c:out value='${formModel.gender == null ? "" : (formModel.gender ? 1 : 0)}'/>"
         data-class-name="<c:out value='${formModel.className}'/>"
         data-school-id="<c:out value='${formModel.schoolId}'/>"
         data-parent-id="<c:out value='${formModel.parentId}'/>"
         data-status="<c:out value='${formModel.status == null ? "" : (formModel.status ? 1 : 0)}'/>">
    </div>
</c:if>

<div id="studentModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeStudentModal()">&times;</span>
        <h3 id="studentModalTitle" style="margin-bottom: 20px;">生徒の新規登録</h3>
        <form method="post"
              action="${pageContext.request.contextPath}/admin/students"
              id="studentForm">
            <input type="hidden" name="action" id="studentFormAction" value="create">
            <input type="hidden" name="id" id="studentId">

            <div class="form-group">
                <label>学籍番号 *</label>
                <input type="text" name="sno" id="studentSno"
                       placeholder="学籍番号を入力してください" required>
            </div>
            <div style="display:flex; gap:12px;">
                <div class="form-group" style="flex:1;">
                    <label>姓 *</label>
                    <input type="text" name="firstName" id="studentFirstName"
                           placeholder="姓を入力してください" required>
                </div>
                <div class="form-group" style="flex:1;">
                    <label>名 *</label>
                    <input type="text" name="lastName" id="studentLastName"
                           placeholder="名を入力してください" required>
                </div>
            </div>
            <div class="form-group">
                <label>性別 *</label>
                <select name="gender" id="studentGender" required>
                    <option value="">選択してください</option>
                    <option value="0">男</option>
                    <option value="1">女</option>
                </select>
            </div>
            <div class="form-group">
                <label>学年・クラス *</label>
                <input type="text" name="className" id="studentClassName"
                       placeholder="例：3年2組" required>
            </div>
            <div class="form-group">
                <label>所属学校</label>
                <select name="schoolId" id="studentSchoolId">
                    <option value="">学校を選択してください</option>
                    <c:forEach var="school" items="${schools}">
                        <option value="${school.id}">${school.schoolName}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label>保護者</label>
                <select name="parentId" id="studentParentId">
                    <option value="">保護者を選択してください</option>
                    <c:forEach var="parent" items="${parents}">
                        <option value="${parent.id}">${parent.firstName}${parent.lastName}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label>ステータス *</label>
                <select name="status" id="studentStatus" required>
                    <option value="1">有効</option>
                    <option value="0">無効</option>
                </select>
            </div>
            <div style="display:flex; gap:12px;">
                <button type="submit" class="btn btn-primary" style="flex:1;">保存</button>
                <button type="button" class="btn btn-secondary" style="flex:1;"
                        onclick="closeStudentModal()">キャンセル</button>
            </div>
        </form>
    </div>
</div>

<script>
    function confirmDelete() {
        return confirm('この生徒を削除してもよろしいですか？');
    }

    const studentModal = document.getElementById('studentModal');
    const studentModalTitle = document.getElementById('studentModalTitle');
    const studentForm = document.getElementById('studentForm');
    const studentFormAction = document.getElementById('studentFormAction');
    const studentId = document.getElementById('studentId');
    const studentSno = document.getElementById('studentSno');
    const studentFirstName = document.getElementById('studentFirstName');
    const studentLastName = document.getElementById('studentLastName');
    const studentGender = document.getElementById('studentGender');
    const studentClassName = document.getElementById('studentClassName');
    const studentSchoolId = document.getElementById('studentSchoolId');
    const studentParentId = document.getElementById('studentParentId');
    const studentStatus = document.getElementById('studentStatus');

    function openStudentModal(mode, preset = {}) {
        if (mode === 'edit') {
            studentModalTitle.textContent = '生徒情報の編集';
            studentFormAction.value = 'update';
            studentId.value = preset.id || '';
        } else {
            studentModalTitle.textContent = '生徒の新規登録';
            studentFormAction.value = 'create';
            studentId.value = '';
            studentForm.reset();
        }

        studentSno.value = preset.sno || '';
        studentFirstName.value = preset.firstName || '';
        studentLastName.value = preset.lastName || '';
        studentGender.value = preset.gender != null && preset.gender !== '' ? preset.gender : '';
        studentClassName.value = preset.className || '';
        studentSchoolId.value = preset.schoolId || '';
        studentParentId.value = preset.parentId || '';
        studentStatus.value = preset.status != null && preset.status !== '' ? preset.status : '1';

        studentModal.style.display = 'block';
        studentSno.focus();
    }

    function openStudentModalFromRow(button) {
        const dataset = button.dataset;
        openStudentModal('edit', {
            id: dataset.id,
            sno: dataset.sno,
            firstName: dataset.firstName,
            lastName: dataset.lastName,
            gender: dataset.gender,
            className: dataset.className,
            schoolId: dataset.schoolId,
            parentId: dataset.parentId,
            status: dataset.status
        });
    }

    function closeStudentModal() {
        studentModal.style.display = 'none';
    }

    window.addEventListener('click', function(event) {
        if (event.target === studentModal) {
            closeStudentModal();
        }
    });

    document.addEventListener('DOMContentLoaded', function() {
        const preset = document.getElementById('studentPreset');
        const hasFormError = ${not empty formError ? "true" : "false"};
        const hasEditPreset = ${not empty editStudent ? "true" : "false"};
        if (preset && (hasFormError || hasEditPreset)) {
            openStudentModal(preset.dataset.mode || 'create', {
                id: preset.dataset.id,
                sno: preset.dataset.sno,
                firstName: preset.dataset.firstName,
                lastName: preset.dataset.lastName,
                gender: preset.dataset.gender,
                className: preset.dataset.className,
                schoolId: preset.dataset.schoolId,
                parentId: preset.dataset.parentId,
                status: preset.dataset.status
            });
        } else if (hasFormError && !preset) {
            openStudentModal('create');
        }
    });
</script>
</body>
</html>