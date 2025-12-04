package com.graduation.trafficstudysystem.domain.vo;

import java.util.List;

/**
 * ページング結果クラス
 *
 * @param <T> データ型
 */
public class PageResult<T> {

    private final List<T> list;        // 現在のページのデータ一覧
    private final long total;          // 総件数
    private final int pages;           // 総ページ数

    public PageResult(List<T> list, long total, int pages) {
        this.list = list;
        this.total = total;
        this.pages = pages;
    }

    public static <T> PageResult<T> of(List<T> list, long total, int pages) {
        return new PageResult<>(list, total, pages);
    }

    @Override
    public String toString() {
        return "PageResult{" +
                "list=" + list +
                ", total=" + total +
                ", pages=" + pages +
                '}';
    }
}