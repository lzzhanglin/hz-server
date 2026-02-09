package com.ruoyi.manage.controller;


import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.manage.domain.HzClient;
import com.ruoyi.manage.service.HzClientService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api("客户信息管理")
@RestController
@RequestMapping("/client")
public class HzClientController extends BaseController {

    @Autowired
    private HzClientService hzClientService;

    /**
     * 获取客户列表
     */
    @ApiOperation("获取客户列表")
    @GetMapping("/list")
    public TableDataInfo list(HzClient client) {
        startPage();
        List<HzClient> list = hzClientService.selectHzClientList(client);
        return getDataTable(list);
    }

    /**
     * 获取客户详细信息
     */
    @GetMapping("/{id}")
    public HzClient getInfo(@PathVariable Integer id) {
        return hzClientService.selectHzClientById(id);
    }

    /**
     * 新增客户
     */
    @PostMapping
    public int add(@RequestBody HzClient client) {
        return hzClientService.insertHzClient(client);
    }

    /**
     * 修改客户
     */
    @PutMapping
    public int edit(@RequestBody HzClient client) {
        return hzClientService.updateHzClient(client);
    }

    /**
     * 删除客户（逻辑删除）
     */
    @DeleteMapping("/{ids}")
    public int remove(@PathVariable Integer[] ids) {
        return hzClientService.deleteHzClientByIds(ids);
    }

    /**
     * 分页查询
     */
    @GetMapping("/page")
    public List<HzClient> page(HzClient client,
                               @RequestParam(defaultValue = "0") Integer offset,
                               @RequestParam(defaultValue = "10") Integer limit) {
        return hzClientService.selectHzClientListByPage(client, offset, limit);
    }
}
