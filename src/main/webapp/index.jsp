<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>交通安全学習システム</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Microsoft YaHei', 'PingFang SC', Arial, sans-serif;
            background: #667eea;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .welcome-container {
            text-align: center;
            color: white;
            animation: fadeIn 1s ease;
        }

        @keyframes fadeIn {
            from {
                opacity: 0;
                transform: translateY(-30px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .logo {
            font-size: 120px;
            margin-bottom: 20px;
            animation: bounce 2s infinite;
        }

        @keyframes bounce {
            0%, 100% {
                transform: translateY(0);
            }
            50% {
                transform: translateY(-20px);
            }
        }

        .title {
            font-size: 48px;
            font-weight: bold;
            margin-bottom: 20px;
            text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.2);
        }

        .subtitle {
            font-size: 24px;
            margin-bottom: 50px;
            opacity: 0.9;
        }

        .button-group {
            display: flex;
            gap: 30px;
            justify-content: center;
            flex-wrap: wrap;
        }

        .entry-card {
            background: white;
            color: #333;
            padding: 40px 50px;
            border-radius: 8px;
            text-decoration: none;
            transition: all 0.3s ease;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.15);
            min-width: 250px;
        }

        .entry-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.25);
        }

        .entry-icon {
            font-size: 64px;
            margin-bottom: 15px;
        }

        .entry-title {
            font-size: 24px;
            font-weight: bold;
            margin-bottom: 10px;
        }

        .entry-desc {
            font-size: 14px;
            color: #666;
        }

    </style>
</head>
<body>
    <div class="welcome-container">
        <div class="logo">🚸</div>
        <h1 class="title">交通安全学習システム</h1>
        <p class="subtitle">小学生向け交通安全VR訓練・データ分析プラットフォーム</p>
        
        <div class="button-group">
            <a href="login.jsp?role=admin" class="entry-card">
                <div class="entry-icon">👨‍💼</div>
                <div class="entry-title">管理者ログイン</div>
                <div class="entry-desc">開発者／学校管理者向け入口</div>
            </a>
            
            <a href="login.jsp?role=parent" class="entry-card">
                <div class="entry-icon">👨‍👩‍👦</div>
                <div class="entry-title">保護者向け</div>
                <div class="entry-desc">保護者用入口。お子さまの学習状況を確認できます</div>
            </a>
        </div>
    </div>

    <script>
        // ログインページへ自動遷移（任意）
        // setTimeout(function() {
        //     window.location.href = 'login.jsp';
        // }, 3000);
    </script>
</body>
</html>