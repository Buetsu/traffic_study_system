<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>${student.firstName}${student.lastName}の学習統計 - 保護者向け</title>
    <link rel="stylesheet" href="../css/common.css">
    <script src="${pageContext.request.contextPath}/js/echarts.js"></script>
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
        .back-btn {
            padding: 8px 16px;
            background: #667eea;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            font-size: 14px;
            transition: background 0.3s;
        }
        .back-btn:hover {
            background: #5568d3;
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
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(4, 1fr);
            gap: 16px;
            margin-bottom: 24px;
        }
        .stat-card {
            background: white;
            border-radius: 10px;
            padding: 16px 18px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
            display: flex;
            flex-direction: column;
            justify-content: space-between;
            min-height: 90px;
        }
        .stat-icon {
            font-size: 20px;
            margin-bottom: 6px;
        }
        .stat-value {
            font-size: 22px;
            font-weight: bold;
            color: #333;
            margin-bottom: 4px;
        }
        .stat-label {
            font-size: 13px;
            color: #888;
        }
        .charts-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 20px;
            margin-bottom: 30px;
        }
        .chart-card {
            background: #fff;
            border-radius: 10px;
            padding: 20px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
        }
        .card-title {
            font-size: 16px;
            font-weight: 600;
            margin-bottom: 10px;
            color: #333;
        }
        .chart {
            width: 100%;
            height: 360px;
        }
        .alert-section {
            background: white;
            border-radius: 10px;
            padding: 25px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
            margin-top: 30px;
        }
        .alert-title {
            font-size: 20px;
            font-weight: bold;
            color: #333;
            margin-bottom: 20px;
            display: flex;
            align-items: center;
            gap: 10px;
        }
        .alert-list {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 15px;
        }
        .alert-item {
            padding: 15px;
            border-radius: 10px;
            border-left: 4px solid #f56565;
            background: #fff5f5;
        }
        .alert-item.warning {
            border-left-color: #fbbf24;
            background: #fffbeb;
        }
        .alert-item.info {
            border-left-color: #3b82f6;
            background: #eff6ff;
        }
        .alert-item-title {
            font-weight: 600;
            color: #333;
            margin-bottom: 8px;
            font-size: 15px;
        }
        .alert-item-content {
            color: #666;
            font-size: 14px;
            line-height: 1.6;
        }
        @media (max-width: 1024px) {
            .stats-grid {
                grid-template-columns: repeat(2, 1fr);
            }
            .charts-grid {
                grid-template-columns: 1fr;
            }
            .alert-list {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
<div class="container">
    <div class="top-bar">
        <div>
            <div class="top-title">📊 ${student.firstName}${student.lastName} の学習統計</div>
            <div style="margin-top: 4px; font-size: 13px; color: #777;">
                学籍番号：${student.sno} | クラス：${student.className}
            </div>
        </div>
        <div style="display: flex; align-items: center; gap: 16px;">
            <a href="${pageContext.request.contextPath}/parent/students" class="back-btn">← 子ども一覧へ戻る</a>
            <div class="nav-links">
                <a href="${pageContext.request.contextPath}/parent/dashboard">学習概要</a>
                <a href="${pageContext.request.contextPath}/parent/students">私の子ども</a>
                <a href="${pageContext.request.contextPath}/parent/records">訓練記録</a>
                <a href="${pageContext.request.contextPath}/login.jsp">ログアウト</a>
            </div>
        </div>
    </div>

    <!-- 統計カード -->
    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-icon">📝</div>
            <div class="stat-value">${totalTrainings}</div>
            <div class="stat-label">総訓練回数</div>
        </div>
        <div class="stat-card">
            <div class="stat-icon">⭐</div>
            <div class="stat-value">${avgScore}</div>
            <div class="stat-label">平均スコア</div>
        </div>
        <div class="stat-card">
            <div class="stat-icon">🎯</div>
            <div class="stat-value">${avgAccuracyPercent}%</div>
            <div class="stat-label">平均正答率</div>
        </div>
        <div class="stat-card">
            <div class="stat-icon">📈</div>
            <div class="stat-value">${gradeExcellent + gradeGood + gradePass + gradeFail}</div>
            <div class="stat-label">成績記録数</div>
        </div>
    </div>

    <!-- グラフエリア -->
    <div class="charts-grid">
        <div class="chart-card">
            <div class="card-title">📈 過去1週間の訓練回数推移</div>
            <div id="trendChart" class="chart"></div>
        </div>
        <div class="chart-card">
            <div class="card-title">🏷️ 成績レベル分布</div>
            <div id="levelChart" class="chart"></div>
        </div>
    </div>

    <!-- 警告／アドバイス -->
    <div class="alert-section">
        <div class="alert-title">
            <span>⚠️</span>
            <span>学習アドバイス・注意事項</span>
        </div>
        <div class="alert-list">
            <div class="alert-item">
                <div class="alert-item-title">🔴 低スコア記録の注意</div>
                <div class="alert-item-content">
                    もしお子さまのスコアが60点未満の訓練があれば、理解向上のために間違えた問題を一緒に振り返ることをおすすめします。
                </div>
            </div>
            <div class="alert-item warning">
                <div class="alert-item-title">🟡 訓練頻度の目安</div>
                <div class="alert-item-content">
                    毎週2〜3回程度の訓練を継続することで、交通安全知識の定着と良い学習習慣につながります。
                </div>
            </div>
            <div class="alert-item info">
                <div class="alert-item-title">🔵 学習進捗の確認</div>
                <div class="alert-item-content">
                    訓練記録や統計レポートを定期的に確認し、理解状況を把握することで早めのサポートが可能になります。
                </div>
            </div>
            <div class="alert-item">
                <div class="alert-item-title">🔴 苦手分野の強化</div>
                <div class="alert-item-content">
                    特定の知識点で間違いが多い場合は、重点的な練習を行い理解を深めることが効果的です。
                </div>
            </div>
            <div class="alert-item warning">
                <div class="alert-item-title">🟡 学習意欲のサポート</div>
                <div class="alert-item-content">
                    困難に直面しても諦めず続けられるよう、励ましながら学習をサポートすることが大切です。
                </div>
            </div>
            <div class="alert-item info">
                <div class="alert-item-title">🔵 家庭と学校の協力</div>
                <div class="alert-item-content">
                    学校と連携しながら、お子さまの交通安全学習を一緒に見守ることをおすすめします。
                </div>
            </div>
        </div>
    </div>
</div>

<script>
    // 過去1週間の訓練回数推移
    var trendChart = echarts.init(document.getElementById('trendChart'));
    var trendOption = {
        tooltip: {
            trigger: 'axis'
        },
        xAxis: {
            type: 'category',
            data: [${trendLabels}],
            axisLine: { lineStyle: { color: '#999' } }
        },
        yAxis: {
            type: 'value',
            name: '訓練回数',
            min: 0,
            axisLine: { lineStyle: { color: '#999' } }
        },
        series: [{
            data: [${trendCounts}],
            type: 'line',
            smooth: true,
            areaStyle: { color: 'rgba(102, 126, 234, 0.2)' },
            lineStyle: { color: '#667eea', width: 3 },
            itemStyle: { color: '#667eea' }
        }]
    };
    trendChart.setOption(trendOption);

    // 成績レベル分布
    var levelChart = echarts.init(document.getElementById('levelChart'));
    var levelOption = {
        tooltip: {
            trigger: 'item',
            formatter: '{b}: {c}回 ({d}%)'
        },
        legend: {
            orient: 'vertical',
            right: 10,
            top: 'center'
        },
        series: [{
            type: 'pie',
            radius: ['40%', '70%'],
            avoidLabelOverlap: false,
            itemStyle: {
                borderRadius: 10,
                borderColor: '#fff',
                borderWidth: 2
            },
            label: {
                show: true,
                formatter: '{b}\n{d}%'
            },
            data: [
                { value: ${gradeExcellent}, name: '優秀', itemStyle: { color: '#22c55e' } },
                { value: ${gradeGood}, name: '良好', itemStyle: { color: '#3b82f6' } },
                { value: ${gradePass}, name: '合格', itemStyle: { color: '#f97316' } },
                { value: ${gradeFail}, name: '改善が必要', itemStyle: { color: '#ef4444' } }
            ]
        }]
    };
    levelChart.setOption(levelOption);

    window.addEventListener('resize', function () {
        trendChart.resize();
        levelChart.resize();
    });
</script>
</body>
</html>