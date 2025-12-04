<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>私の子ども - 保護者向け</title>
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
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 24px;
        }
        .top-title {
            font-size: 24px;
            font-weight: bold;
            color: #333;
        }
        .nav-links a {
            margin-left: 16px;
            text-decoration: none;
            color: #666;
            font-size: 14px;
        }
        .nav-links a.active {
            color: #667eea;
            font-weight: bold;
        }
        .card {
            background: white;
            border-radius: 10px;
            padding: 20px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
        }
        .page-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 16px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }
        th, td {
            padding: 10px 12px;
            border-bottom: 1px solid #f0f0f0;
            font-size: 14px;
        }
        th {
            background: #fafafa;
            text-align: left;
            color: #666;
        }
        .actions {
            display: flex;
            gap: 8px;
        }
        .message {
            padding: 12px 16px;
            border-radius: 8px;
            margin-bottom: 16px;
        }
        .message-success { background: #ecfdf3; color: #047857; border: 1px solid #6ee7b7; }
        .message-error { background: #fef2f2; color: #b91c1c; border: 1px solid #fecaca; }
        .modal {
            display: none;
            position: fixed;
            z-index: 999;
            left: 0;
            top: 0;
            width: 100%;
            height: 100%;
            overflow: auto;
            background-color: rgba(0,0,0,0.4);
        }
        .modal-content {
            background-color: #fefefe;
            margin: 8% auto;
            padding: 20px 24px;
            border: 1px solid #888;
            width: 400px;
            border-radius: 10px;
        }
        .close {
            color: #aaa;
            float: right;
            font-size: 24px;
            font-weight: bold;
            cursor: pointer;
        }
        .close:hover {
            color: #000;
        }
        .form-group label {
            display: block;
            margin-bottom: 6px;
            font-size: 14px;
            color: #555;
        }
        .form-group input, .form-group select {
            width: 100%;
            padding: 8px 10px;
            border-radius: 6px;
            border: 1px solid #dcdfe6;
            font-size: 14px;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="top-bar">
        <div class="top-title">👪 私の子ども</div>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/parent/dashboard">学習概要</a>
            <a href="${pageContext.request.contextPath}/parent/students" class="active">私の子ども</a>
            <a href="${pageContext.request.contextPath}/parent/records">訓練記録</a>
            <a href="${pageContext.request.contextPath}/login.jsp">ログアウト</a>
        </div>
    </div>

    <div class="card">
        <div class="page-header">
            <div>
                <h3 style="margin:0;">子ども一覧</h3>
                <p style="margin:4px 0 0;color:#777;font-size:13px;">現在の保護者名義のお子さま情報の追加・編集・削除ができます</p>
            </div>
            <button class="btn btn-primary" onclick="openStudentModal('create')">➕ 子どもを追加</button>
        </div>

        <c:if test="${not empty successMsg}">
            <div class="message message-success">${successMsg}</div>
        </c:if>
        <c:if test="${not empty formError}">
            <div class="message message-error">${formError}</div>
        </c:if>

        <form method="get" action="${pageContext.request.contextPath}/parent/students" style="margin-bottom: 12px; display:flex; gap:10px;">
            <input type="text" name="keyword" value="${keyword}" placeholder="学籍番号／氏名で検索" style="flex:1; padding:8px 10px; border-radius:6px; border:1px solid #dcdfe6;">
            <button type="submit" class="btn btn-primary">検索</button>
            <a href="${pageContext.request.contextPath}/parent/students" class="btn btn-secondary">リセット</a>
        </form>

        <table>
            <thead>
            <tr>
                <th>学籍番号</th>
                <th>氏名</th>
                <th>性別</th>
                <th>学年／クラス</th>
                <th>状態</th>
                <th style="width:220px;">操作</th>
            </tr>
            </thead>
            <tbody>
            <c:if test="${empty students}">
                <tr>
                    <td colspan="6" style="text-align:center;color:#999;">子どもの情報がまだ登録されていません</td>
                </tr>
            </c:if>
            <c:forEach var="s" items="${students}">
                <tr>
                    <td>${s.sno}</td>
                    <td>${s.firstName}${s.lastName}</td>
                    <td><c:out value="${s.gender ? '女' : '男'}"/></td>
                    <td>${s.className}</td>
                    <td>
                        <c:choose>
                            <c:when test="${s.status}">
                                <span style="color:#16a34a;">有効</span>
                            </c:when>
                            <c:otherwise>
                                <span style="color:#dc2626;">無効</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <div class="actions">
                            <a href="${pageContext.request.contextPath}/parent/child-statistics?id=${s.id}" 
                               class="btn btn-info btn-sm" 
                               style="text-decoration: none; display: inline-block;">📊 統計を見る</a>
                            <button type="button"
                                    class="btn btn-primary btn-sm"
                                    data-id="${s.id}"
                                    data-sno="${s.sno}"
                                    data-first-name="${s.firstName}"
                                    data-last-name="${s.lastName}"
                                    data-gender="${s.gender ? '1' : '0'}"
                                    data-class-name="${s.className}"
                                    data-status="${s.status ? '1' : '0'}"
                                    onclick="openStudentModalFromRow(this)">編集</button>
                            <form method="post" action="${pageContext.request.contextPath}/parent/students" onsubmit="return confirmDelete();" style="display: inline;">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="${s.id}">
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

<c:set var="formModel" value="${formData != null ? formData : editStudent}"/>
<c:if test="${not empty formModel}">
    <div id="studentPreset"
         data-mode="${not empty formModel.id ? 'edit' : 'create'}"
         data-id="${formModel.id}"
         data-sno="${formModel.sno}"
         data-first-name="${formModel.firstName}"
         data-last-name="${formModel.lastName}"
         data-gender="${formModel.gender == null ? '' : (formModel.gender ? 1 : 0)}"
         data-class-name="${formModel.className}"
         data-status="${formModel.status == null ? '' : (formModel.status ? 1 : 0)}">
    </div>
</c:if>

<div id="studentModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeStudentModal()">&times;</span>
        <h3 id="studentModalTitle" style="margin-bottom: 16px;">子どもを追加</h3>
        <form method="post" action="${pageContext.request.contextPath}/parent/students" id="studentForm">
            <input type="hidden" name="action" id="studentFormAction" value="create">
            <input type="hidden" name="id" id="studentId">
            <div class="form-group">
                <label>学籍番号 *</label>
                <input type="text" name="sno" id="studentSno" required>
            </div>
            <div style="display:flex; gap:10px;">
                <div class="form-group" style="flex:1;">
                    <label>姓 *</label>
                    <input type="text" name="firstName" id="studentFirstName" required>
                </div>
                <div class="form-group" style="flex:1;">
                    <label>名 *</label>
                    <input type="text" name="lastName" id="studentLastName" required>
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
                <label>学年／クラス *</label>
                <input type="text" name="className" id="studentClassName" required>
            </div>
            <div class="form-group">
                <label>状態 *</label>
                <select name="status" id="studentStatus" required>
                    <option value="1">有効</option>
                    <option value="0">無効</option>
                </select>
            </div>
            <div style="display:flex; gap:10px; margin-top:10px;">
                <button type="submit" class="btn btn-primary" style="flex:1;">保存</button>
                <button type="button" class="btn btn-secondary" style="flex:1;" onclick="closeStudentModal()">キャンセル</button>
            </div>
        </form>
    </div>
</div>

<script>
    function confirmDelete() {
        return confirm('この子どもの情報を削除してもよろしいですか？');
    }

    const studentModal = document.getElementById('studentModal');
    const studentForm = document.getElementById('studentForm');
    const studentFormAction = document.getElementById('studentFormAction');
    const studentId = document.getElementById('studentId');
    const studentSno = document.getElementById('studentSno');
    const studentFirstName = document.getElementById('studentFirstName');
    const studentLastName = document.getElementById('studentLastName');
    const studentGender = document.getElementById('studentGender');
    const studentClassName = document.getElementById('studentClassName');
    const studentStatus = document.getElementById('studentStatus');
    const studentModalTitle = document.getElementById('studentModalTitle');

    function openStudentModal(mode, preset = {}) {
        studentFormAction.value = mode;
        if (mode === 'create') {
            studentModalTitle.textContent = '子どもを追加';
            studentId.value = '';
            studentSno.value = '';
            studentFirstName.value = '';
            studentLastName.value = '';
            studentGender.value = '';
            studentClassName.value = '';
            studentStatus.value = '1';
        } else {
            studentModalTitle.textContent = '子どもの情報を編集';
            studentId.value = preset.id || '';
            studentSno.value = preset.sno || '';
            studentFirstName.value = preset.firstName || '';
            studentLastName.value = preset.lastName || '';
            studentGender.value = preset.gender || '';
            studentClassName.value = preset.className || '';
            studentStatus.value = preset.status || '1';
        }
        studentModal.style.display = 'block';
    }

    function openStudentModalFromRow(btn) {
        const d = btn.dataset;
        openStudentModal('update', {
            id: d.id,
            sno: d.sno,
            firstName: d.firstName,
            lastName: d.lastName,
            gender: d.gender,
            className: d.className,
            status: d.status
        });
    }

    function closeStudentModal() {
        studentModal.style.display = 'none';
    }

    window.addEventListener('click', function (e) {
        if (e.target === studentModal) {
            closeStudentModal();
        }
    });

    document.addEventListener('DOMContentLoaded', function () {
        const preset = document.getElementById('studentPreset');
        if (preset) {
            openStudentModal(preset.dataset.mode, {
                id: preset.dataset.id,
                sno: preset.dataset.sno,
                firstName: preset.dataset.firstName,
                lastName: preset.dataset.lastName,
                gender: preset.dataset.gender,
                className: preset.dataset.className,
                status: preset.dataset.status
            });
        }
    });
</script>
</body>
</html>