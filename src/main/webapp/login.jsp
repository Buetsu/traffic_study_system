<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    // URLパラメータ role を取得し、該当するログインタブを自動選択するための処理
    String roleParam = request.getParameter("role");
    String defaultTab = "admin";
    if ("parent".equals(roleParam)) {
        defaultTab = "parent";
    }
    // session に activeTab が存在しない場合は、URL パラメータの値を使用する
    if (session.getAttribute("activeTab") == null) {
        session.setAttribute("activeTab", defaultTab);
    }
%>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ログイン - 交通安全学習システム</title>
    <link rel="stylesheet" href="css/common.css">
    <style>
        body {
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            background: #f5f7fa;
        }

        /* 以前の単一カードレイアウトに戻す */
        .login-container {
            background: white;
            border-radius: 8px;
            padding: 50px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 450px;
            animation: fadeIn 0.5s ease;
        }

        @keyframes fadeIn {
            from {
                opacity: 0;
                transform: translateY(-20px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .login-header {
            text-align: center;
            margin-bottom: 40px;
        }

        .login-icon {
            font-size: 80px;
            margin-bottom: 10px;
        }

        .login-title {
            font-size: 28px;
            font-weight: bold;
            color: #667eea;
            margin-bottom: 10px;
        }

        .login-subtitle {
            color: #666;
            font-size: 14px;
        }

        /* タブのスタイル（元のデザインを踏襲） */
        .login-tabs {
            display: flex;
            margin-bottom: 30px;
            border-radius: 5px;
            overflow: hidden;
            background: #f0f0f0;
        }

        .tab {
            flex: 1;
            padding: 12px;
            text-align: center;
            cursor: pointer;
            border: none;
            background: transparent;
            font-size: 16px;
            transition: all 0.3s ease;
        }

        .tab.active {
            background: #667eea;
            color: white;
        }

        .form-group {
            margin-bottom: 25px;
        }

        .input-wrapper {
            position: relative;
        }

        .input-icon {
            position: absolute;
            left: 15px;
            top: 50%;
            transform: translateY(-50%);
            font-size: 20px;
        }

        .form-group input {
            padding-left: 45px;
            border-radius: 5px;
            border: 1px solid #dcdfe6;
        }

        .form-group select {
            width: 100%;
            padding-left: 45px;
            padding-right: 15px;
            border-radius: 5px;
            height: 48px;
            appearance: none;
            -webkit-appearance: none;
            -moz-appearance: none;
            border: 1px solid #dcdfe6;
        }

        .login-btn {
            width: 100%;
            padding: 15px;
            font-size: 16px;
            font-weight: bold;
            margin-top: 10px;
            border-radius: 5px;
        }

        .tips {
            text-align: center;
            margin-top: 20px;
            padding: 15px;
            background: #e8f5e9;
            border-radius: 10px;
            color: #2e7d32;
            font-size: 14px;
        }

        /* バリデーション失敗時にブラウザが input/select に赤枠などのデフォルトスタイルを付与しないようにする */
        .form-group input:required:invalid,
        .form-group input:required:valid,
        .form-group select:required:invalid,
        .form-group select:required:valid {
            box-shadow: none;
            outline: none;
            border-color: #dcdfe6;
        }
    </style>
</head>
<body>
    <div class="login-container">
        <div class="login-header">
            <div class="login-icon">🚸</div>
            <div class="login-title">交通安全学習システム</div>
            <div class="login-subtitle">小学生向け交通安全VR訓練プラットフォーム</div>
        </div>

        <c:set var="roleParam" value="<%=roleParam%>" />
        <c:set var="initialTab" value="${not empty roleParam ? roleParam : (empty activeTab ? 'admin' : activeTab)}" />
        
        <div class="login-tabs">
            <button class="tab ${initialTab == 'admin' ? 'active' : ''}" id="adminTab" onclick="switchTab('admin', event)">管理者用</button>
            <button class="tab ${initialTab == 'parent' ? 'active' : ''}" id="parentTab" onclick="switchTab('parent', event)">保護者用</button>
        </div>

        <!-- 管理者ログイン -->
        <div id="adminPanel" style="${initialTab == 'admin' ? '' : 'display:none;'}">
            <form id="adminLoginForm" method="post" action="${pageContext.request.contextPath}/admin/login">
                <c:if test="${not empty errorMsg and (empty activeTab || activeTab == 'admin')}">
            <div style="padding: 12px; background: #ffebee; color: #c62828; border-radius: 5px; margin-bottom: 20px; text-align: center;">
                ⚠️ ${errorMsg}
            </div>
            </c:if>
            
            <div class="form-group">
                <label>ユーザー名</label>
                <div class="input-wrapper">
                    <span class="input-icon">👤</span>
                    <input type="text" name="username" id="username" 
                           value="${not empty username ? username : ''}" 
                           placeholder="ユーザー名を入力してください" required>
                </div>
            </div>

            <div class="form-group">
                <label>パスワード</label>
                <div class="input-wrapper">
                    <span class="input-icon">🔒</span>
                    <input type="password" name="password" id="password" placeholder="パスワードを入力してください" required>
                </div>
            </div>

                <!-- ユーザー種別選択を下部に配置 -->
                <div class="form-group">
                    <label>ユーザー種別</label>
                    <div class="input-wrapper">
                        <span class="input-icon">🧩</span>
                        <select name="type" id="type" required>
                            <option value="0" <c:if test="${empty type || type == '0'}">selected</c:if>>開発者</option>
                            <option value="1" <c:if test="${type == '1'}">selected</c:if>>学校管理者</option>
                        </select>
                    </div>
                </div>

                <button type="submit" class="btn btn-primary login-btn">管理画面にログイン</button>

        <div class="tips">
                    💡 ヒント：事前に設定された管理者アカウントでログインしてください
                </div>
            </form>
        </div>

        <!-- 保護者ログイン -->
        <div id="parentPanel" style="${initialTab == 'parent' ? '' : 'display:none;'}">
            <form id="parentLoginForm" method="post" action="${pageContext.request.contextPath}/parent/login">
                <c:if test="${not empty parentErrorMsg and activeTab == 'parent'}">
                    <div style="padding: 12px; background: #ffebee; color: #c62828; border-radius: 5px; margin-bottom: 20px; text-align: center;">
                        ⚠️ ${parentErrorMsg}
                    </div>
                </c:if>

                <div class="form-group">
                    <label>姓</label>
                    <div class="input-wrapper">
                        <span class="input-icon">👪</span>
                        <input type="text" name="firstName" id="parentFirstName"
                               value="${not empty firstName ? firstName : ''}"
                               placeholder="保護者の姓を入力してください" required>
                    </div>
                </div>

                <div class="form-group">
                    <label>名</label>
                    <div class="input-wrapper">
                        <span class="input-icon">🙂</span>
                        <input type="text" name="lastName" id="parentLastName"
                               value="${not empty lastName ? lastName : ''}"
                               placeholder="保護者の名を入力してください" required>
                    </div>
                </div>

                <button type="submit" class="btn btn-secondary login-btn">保護者ログイン</button>

                <div class="tips" style="background:#e3f2fd; color:#1565c0;">
                    💡 ヒント：保護者としてログインすると、紐づけられたお子さまの訓練記録やレポートを確認できます
                </div>
            </form>
        </div>
    </div>

    <script>
        // ページ読み込み時に URL パラメータに応じてタブを自動切り替える
        document.addEventListener('DOMContentLoaded', function() {
            const urlParams = new URLSearchParams(window.location.search);
            const role = urlParams.get('role');
            if (role === 'parent') {
                switchTab('parent', {target: document.getElementById('parentTab')});
            } else if (role === 'admin' || !role) {
                switchTab('admin', {target: document.getElementById('adminTab')});
            }
        });
        
        function switchTab(tab, event) {
            const tabs = document.querySelectorAll('.tab');
            tabs.forEach(t => t.classList.remove('active'));
            if (event && event.target) {
                event.target.classList.add('active');
            } else {
                // event がない場合は手動で設定
                if (tab === 'admin') {
                    document.getElementById('adminTab').classList.add('active');
                } else {
                    document.getElementById('parentTab').classList.add('active');
                }
            }
            
            const adminPanel = document.getElementById('adminPanel');
            const parentPanel = document.getElementById('parentPanel');
            if (tab === 'admin') {
                adminPanel.style.display = '';
                parentPanel.style.display = 'none';
            } else {
                adminPanel.style.display = 'none';
                parentPanel.style.display = '';
            }
        }
    </script>
</body>
</html>