<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>学習概要 - 保護者向け</title>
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
        .top-subtitle {
            margin-top: 4px;
            font-size: 13px;
            color: #777;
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
            background: #fff;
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
        @media (max-width: 1024px) {
            .stats-grid {
                grid-template-columns: repeat(2, 1fr);
            }
            .charts-grid {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
<div class="container">
    <div class="top-bar">
        <div>
            <div class="top-title">📊 子どもの学習概要</div>
            <div class="top-subtitle">
                保護者：
                <c:out value="${parentName}"/>
                、お子さまの人数：
                <c:out value="${childCount}"/>
            </div>
        </div>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/parent/dashboard" class="active">学習概要</a>
            <a href="${pageContext.request.contextPath}/parent/students">私の子ども</a>
            <a href="${pageContext.request.contextPath}/parent/records">訓練記録</a>
            <a href="${pageContext.request.contextPath}/login.jsp">ログアウト</a>
        </div>
    </div>

    <!-- 統計カード -->
    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-icon">🧒</div>
            <div class="stat-value">${childCount}</div>
            <div class="stat-label">お子さまの人数</div>
        </div>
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
    </div>

    <!-- グラフエリア -->
    <div class="charts-grid">
        <div class="chart-card">
            <div class="card-title">📈 各お子さまの直近1週間の訓練回数</div>
            <div id="scoreChart" class="chart"></div>
        </div>
        <div class="chart-card">
            <div class="card-title">🏷️ 訓練レベル分布</div>
            <div id="levelChart" class="chart"></div>
        </div>
    </div>
</div>

<script>
    // 各お子さまの直近1週間の訓練回数
    var scoreChart = echarts.init(document.getElementById('scoreChart'));
    var scoreOption = {
        tooltip: {
            trigger: 'axis'
        },
        xAxis: {
            type: 'category',
            data: [${childLabels}],
            axisLine: { lineStyle: { color: '#999' } }
        },
        yAxis: {
            type: 'value',
            name: '直近1週間の訓練回数',
            min: 0,
            axisLine: { lineStyle: { color: '#999' } }
        },
        series: [{
            data: [${childCounts}],
            type: 'bar',
            barWidth: '60%',
            itemStyle: { color: '#667eea' },
            label: {
                show: true,
                position: 'top'
            }
        }]
    };
    scoreChart.setOption(scoreOption);

    // レベル分布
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
        scoreChart.resize();
        levelChart.resize();
    });
</script>
</body>
</html>