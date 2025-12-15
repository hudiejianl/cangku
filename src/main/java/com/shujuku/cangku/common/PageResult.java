package com.shujuku.cangku.common;

import lombok.Data;

import java.util.List;

/**
 * 分页结果类
 * @param <T>
 */
@Data
public class PageResult<T> {
    /**
     * 总记录数
     */
    private Long total;

    /**
     * 数据列表
     */
    private List<T> list;

    public PageResult() {
    }

    public PageResult(Long total, List<T> list) {
        this.total = total;
        this.list = list;
    }
}
