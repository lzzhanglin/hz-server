package com.ruoyi.manage.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.manage.domain.HzClient;
import com.ruoyi.manage.service.HzCommonService;
import com.ruoyi.manage.service.impl.HzCommonServiceImpl;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

@Api("hz通用接口管理")
@RestController
@RequestMapping("/common")
public class HzCommonController {

    @Autowired
    private HzCommonService hzCommonService;
    @ApiOperation("获取客户列表")
    @GetMapping("/getStatInfo")
    public AjaxResult list() {
        AjaxResult result = new AjaxResult();
        HashMap<String, Object> statInfo = hzCommonService.getHzStatInfo();
        result.put("statData", statInfo);
        return result;

    }
}
