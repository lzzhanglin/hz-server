package com.ruoyi.manage.service;

import java.util.HashMap;

public interface HzCommonService {
    /**
     * 查询项目概览统计信息
     *
     * @return 统计信息
     */
    HashMap<String, Object> getHzStatInfo();
}
