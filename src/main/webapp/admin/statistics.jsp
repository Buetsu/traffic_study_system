<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>統計分析 - 交通安全学習システム</title>
    <link rel="stylesheet" href="../css/common.css">
    <script src="${pageContext.request.contextPath}/js/echarts.js"></script>
    <style>
        body {
            background: #f5f6fa;
        }

        .admin-layout {
            display: flex;
            min-height: 100vh;
        }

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

        .main-content {
            flex: 1;
            margin-left: 250px;
            padding: 30px;
        }

        .page-header {
            background: white;
            border-radius: 15px;
            padding: 25px;
            margin-bottom: 30px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
        }

        .stats-grid {
            display: grid;
            grid-template-columns: repeat(4, 1fr);
            gap: 16px;
            margin-bottom: 30px;
        }

        .stat-card {
            background: white;
            border-radius: 10px;
            padding: 20px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
            display: flex;
            flex-direction: column;
            justify-content: space-between;
            min-height: 100px;
        }

        .stat-icon {
            font-size: 24px;
            margin-bottom: 8px;
        }

        .stat-value {
            font-size: 28px;
            font-weight: bold;
            color: #333;
            margin-bottom: 4px;
        }

        .stat-label {
            font-size: 14px;
            color: #888;
        }

        .charts-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 20px;
            margin-bottom: 30px;
        }

        .chart-container {
            background: white;
            border-radius: 15px;
            padding: 25px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
        }

        .card-title {
            font-size: 16px;
            font-weight: 600;
            margin-bottom: 15px;
            color: #333;
        }

        .chart {
            width: 100%;
            height: 400px;
        }

        .alert-section {
            background: white;
            border-radius: 15px;
            padding: 25px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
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
            .sidebar {
                width: 200px;
            }
            .main-content {
                margin-left: 200px;
            }
            .charts-grid {
                grid-template-columns: 1fr;
            }
            .stats-grid {
                grid-template-columns: repeat(2, 1fr);
            }
            .alert-list {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
<c:set var="userType" value="${sessionScope.userType}" />
<c:if test="${empty userType && not empty sessionScope.adminUser}">
    <c:set var="userType" value="${sessionScope.adminUser.type}" />
</c:if>
    <div class="admin-layout">
        <!-- サイドバー -->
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
                <a href="${pageContext.request.contextPath}/admin/statistics" class="menu-item active">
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

        <!-- メインコンテンツ -->
        <div class="main-content">
            <div class="page-header">
                <h1 style="font-size: 28px; margin-bottom: 5px;">📈 統計分析</h1>
                <p style="color: #666; font-size: 14px;">生徒の訓練データを総合的に分析し、課題の発見と改善に役立てます</p>
            </div>

            <!-- 統計カード -->
            <div class="stats-grid">
                <div class="stat-card" style="background: #667eea; color: white;">
                    <div class="stat-icon">👨‍🎓</div>
                    <div class="stat-value" style="color: white;">${totalStudents}</div>
                    <div class="stat-label" style="color: rgba(255,255,255,0.9);">総生徒数</div>
                </div>
                <div class="stat-card" style="background: #28a745; color: white;">
                    <div class="stat-icon">⭐</div>
                    <div class="stat-value" style="color: white;">${totalTrainings}</div>
                    <div class="stat-label" style="color: rgba(255,255,255,0.9);">総訓練回数</div>
                </div>
                <div class="stat-card" style="background: #17a2b8; color: white;">
                    <div class="stat-icon">🎯</div>
                    <div class="stat-value" style="color: white;">${avgAccuracyPercent}%</div>
                    <div class="stat-label" style="color: rgba(255,255,255,0.9);">平均正答率</div>
                </div>
                <div class="stat-card" style="background: #dc3545; color: white;">
                    <div class="stat-icon">⚠️</div>
                    <div class="stat-value" style="color: white;">${avgScore}</div>
                    <div class="stat-label" style="color: rgba(255,255,255,0.9);">平均スコア</div>
                </div>
            </div>

            <!-- グラフ 1 行目 -->
            <div class="charts-grid" style="margin-top: 30px;">
                <!-- 成績レベル分布円グラフ -->
                <div class="chart-container">
                    <div class="card-title">🥧 成績レベル分布</div>
                    <div id="gradeDistChart" class="chart"></div>
                </div>

                <!-- 日別訓練回数推移 -->
                <div class="chart-container">
                    <div class="card-title">📈 日別訓練回数の推移</div>
                    <div id="trendChart" class="chart"></div>
                </div>
            </div>

            <!-- グラフ 2 行目 -->
            <div class="charts-grid">
                <!-- 平均正答率の推移 -->
                <div class="chart-container">
                    <div class="card-title">📊 平均正答率の推移（直近1週間）</div>
                    <div id="accuracyTrendChart" class="chart"></div>
                </div>

                <!-- 平均スコアの推移 -->
                <div class="chart-container">
                    <div class="card-title">📉 平均スコアの推移（直近1週間）</div>
                    <div id="scoreTrendChart" class="chart"></div>
                </div>
            </div>

            <!-- グラフ 3 行目 -->
            <div class="charts-grid">
                <!-- 訓練時間分布 -->
                <div class="chart-container">
                    <div class="card-title">⏱️ 訓練時間の分布</div>
                    <div id="durationChart" class="chart"></div>
                </div>

                <!-- レベル別訓練回数 -->
                <div class="chart-container">
                    <div class="card-title">📊 レベル別訓練回数</div>
                    <div id="levelCountChart" class="chart"></div>
                </div>
            </div>

            <!-- 注意喚起・提案エリア -->
            <div class="alert-section">
                <div class="alert-title">
                    <span>⚠️</span>
                    <span>システムからの注意喚起と提案</span>
                </div>
                <div class="alert-list">
                    <div class="alert-item">
                        <div class="alert-item-title">🔴 低スコア訓練に関する注意</div>
                        <div class="alert-item-content">
                            一部の生徒でスコアが 60 点未満の訓練記録が確認されています。これらの生徒については、学習状況を重点的にフォローし、
                            個別指導や追加訓練の機会を設けることで、交通安全に関する理解度の向上が期待できます。
                        </div>
                    </div>
                    <div class="alert-item warning">
                        <div class="alert-item-title">🟡 訓練頻度不足の可能性</div>
                        <div class="alert-item-content">
                            訓練頻度が少ない生徒が見受けられます。週に 2〜3 回程度の訓練を継続することで、
                            交通安全に関する知識を定着させ、良い学習習慣の形成につながります。
                        </div>
                    </div>
                    <div class="alert-item info">
                        <div class="alert-item-title">🔵 正答率の変動に関する分析</div>
                        <div class="alert-item-content">
                            平均正答率に一定の変動が見られる場合は、問題の難易度構成を確認し、
                            無理のない難易度のステップアップになるよう訓練内容の調整を行うことをおすすめします。
                        </div>
                    </div>
                    <div class="alert-item">
                        <div class="alert-item-title">🔴 訓練時間の異常値に関する注意</div>
                        <div class="alert-item-content">
                            訓練時間が極端に短い、あるいは長い記録が存在する場合は、訓練環境や端末の状態を確認し、
                            技術的なトラブルによって学習効果が損なわれていないかをチェックすることが重要です。
                        </div>
                    </div>
                    <div class="alert-item warning">
                        <div class="alert-item-title">🟡 知識定着の偏り</div>
                        <div class="alert-item-content">
                            交通安全に関する各知識項目において、習熟度にばらつきが見られる場合があります。
                            苦手な分野に絞ったテーマ別訓練を実施することで、全体的な理解度の底上げが期待できます。
                        </div>
                    </div>
                    <div class="alert-item info">
                        <div class="alert-item-title">🔵 学習進捗の定期的なフォロー</div>
                        <div class="alert-item-content">
                            月 1 回程度のペースで学習状況を振り返り、統計情報とあわせて指導方針を見直すことで、
                            生徒一人ひとりに合った継続的な学習支援が可能になります。
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script>
        // 成績レベル分布（円グラフ）
        const gradeDistChart = echarts.init(document.getElementById('gradeDistChart'));
        const gradeDistOption = {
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
                    formatter: '{b}\n{c}回'
                },
                data: [
                    { value: ${gradeExcellent}, name: '優秀(90〜100)', itemStyle: { color: '#43e97b' } },
                    { value: ${gradeGood}, name: '良好(80〜89)', itemStyle: { color: '#667eea' } },
                    { value: ${gradePass}, name: '合格(60〜79)', itemStyle: { color: '#fbbf24' } },
                    { value: ${gradeFail}, name: '不合格(<60)', itemStyle: { color: '#f56565' } }
                ]
            }]
        };
        gradeDistChart.setOption(gradeDistOption);

        // 日別訓練回数の推移
        const trendChart = echarts.init(document.getElementById('trendChart'));
        const trendOption = {
            tooltip: {
                trigger: 'axis'
            },
            xAxis: {
                type: 'category',
                data: [${trendLabels}],
                boundaryGap: false
            },
            yAxis: {
                type: 'value',
                name: '訓練回数'
            },
            series: [{
                data: [${trendCounts}],
                type: 'line',
                smooth: true,
                areaStyle: {
                    color: 'rgba(102, 126, 234, 0.2)'
                },
                lineStyle: {
                    color: '#667eea',
                    width: 3
                },
                itemStyle: {
                    color: '#667eea'
                }
            }]
        };
        trendChart.setOption(trendOption);

        // 平均正答率の推移
        const accuracyTrendChart = echarts.init(document.getElementById('accuracyTrendChart'));
        const accuracyTrendOption = {
            tooltip: {
                trigger: 'axis',
                formatter: '{b}<br/>{a}: {c}%'
            },
            xAxis: {
                type: 'category',
                data: [${trendLabels}],
                boundaryGap: false
            },
            yAxis: {
                type: 'value',
                name: '正答率(%)',
                min: 0,
                max: 100
            },
            series: [{
                name: '平均正答率',
                data: [${accuracyTrends}],
                type: 'line',
                smooth: true,
                areaStyle: {
                    color: 'rgba(67, 233, 123, 0.2)'
                },
                lineStyle: {
                    color: '#43e97b',
                    width: 3
                },
                itemStyle: {
                    color: '#43e97b'
                }
            }]
        };
        accuracyTrendChart.setOption(accuracyTrendOption);

        // 平均スコアの推移
        const scoreTrendChart = echarts.init(document.getElementById('scoreTrendChart'));
        const scoreTrendOption = {
            tooltip: {
                trigger: 'axis',
                formatter: '{b}<br/>{a}: {c}点'
            },
            xAxis: {
                type: 'category',
                data: [${trendLabels}],
                boundaryGap: false
            },
            yAxis: {
                type: 'value',
                name: '平均スコア',
                min: 0,
                max: 100
            },
            series: [{
                name: '平均スコア',
                data: [${scoreTrends}],
                type: 'line',
                smooth: true,
                areaStyle: {
                    color: 'rgba(251, 191, 36, 0.2)'
                },
                lineStyle: {
                    color: '#fbbf24',
                    width: 3
                },
                itemStyle: {
                    color: '#fbbf24'
                }
            }]
        };
        scoreTrendChart.setOption(scoreTrendOption);

        // 訓練時間分布
        const durationChart = echarts.init(document.getElementById('durationChart'));
        const durationOption = {
            tooltip: {
                trigger: 'axis',
                formatter: '{b}<br/>{a}: {c}回'
            },
            xAxis: {
                type: 'category',
                data: ['0〜5分', '5〜10分', '10〜15分', '15〜20分', '20分以上']
            },
            yAxis: {
                type: 'value',
                name: '訓練回数'
            },
            series: [{
                name: '訓練回数',
                data: [${duration0_5}, ${duration5_10}, ${duration10_15}, ${duration15_20}, ${duration20plus}],
                type: 'bar',
                itemStyle: {
                    color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                        { offset: 0, color: '#667eea' },
                        { offset: 1, color: '#764ba2' }
                    ])
                }
            }]
        };
        durationChart.setOption(durationOption);

        // レベル別訓練回数
        const levelCountChart = echarts.init(document.getElementById('levelCountChart'));
        const levelCountOption = {
            tooltip: {
                trigger: 'axis',
                formatter: '{b}<br/>{a}: {c}回'
            },
            xAxis: {
                type: 'category',
                data: ['優秀', '良好', '合格', '不合格']
            },
            yAxis: {
                type: 'value',
                name: '訓練回数'
            },
            series: [{
                name: '訓練回数',
                data: [${excellentCount}, ${goodCount}, ${passCount}, ${failCount}],
                type: 'bar',
                itemStyle: {
                    color: function(params) {
                        const colors = ['#43e97b', '#667eea', '#fbbf24', '#f56565'];
                        return colors[params.dataIndex];
                    }
                }
            }]
        };
        levelCountChart.setOption(levelCountOption);

        // レスポンシブ対応
        window.addEventListener('resize', function() {
            gradeDistChart.resize();
            trendChart.resize();
            accuracyTrendChart.resize();
            scoreTrendChart.resize();
            durationChart.resize();
            levelCountChart.resize();
        });
    </script>
</body>
</html>