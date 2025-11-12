package com.example.aiagent.common;

import lombok.Data;

/**
 * 通用的分页请求类
 *
 * 仅仅分页是不够的。分页的核心问题在于“取哪一页的数据”必须有确定顺序。
 * 假设数据库表 user 里有 100 条记录，分页大小是 10。
 * 如果你写：
 * SELECT * FROM user LIMIT 10 OFFSET 0;
 * 那么数据库会返回任意 10 条数据，因为没有排序（order by），数据库返回结果的顺序是不确定的，可能今天是A到J，明天是K到T。
 *
 * ✅ 加上排序字段后：
 * SELECT * FROM user ORDER BY create_time DESC LIMIT 10 OFFSET 0;
 * 这样就能保证：
 * 第一页永远是最新的 10 条；
 * 第二页是次新的 10 条；
 * 分页查询是稳定的、可重复的。
 *
 *
 * @Data 是 Lombok 提供的注解，用于自动生成 Java Bean 常用方法，极大减少样板代码（boilerplate code）。
 * 当你在类上写了：
 * @Data
 * public class PageRequest { ... }
 *
 * 编译后，Lombok 会自动生成：
 * Getter / Setter
 * toString()
 * equals() 和 hashCode()
 * 无参构造器
 */
@Data
public class PageRequest {

    /**
     * 当前页号
     */
    private int current = 1;

    /**
     * 页面大小
     */
    private int pageSize = 10;

    /**
     * 排序字段
     */
    private String sortField;

    /**
     * 排序顺序（默认升序）
     */
    private String sortOrder = "descend";
}