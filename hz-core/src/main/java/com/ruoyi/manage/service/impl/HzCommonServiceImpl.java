package com.ruoyi.manage.service.impl;

import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.manage.mapper.HzCommonMapper;
import com.ruoyi.manage.service.HzCommonService;
import com.ruoyi.system.service.ISysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Set;

@Service
public class HzCommonServiceImpl implements HzCommonService {

    @Autowired
    private SysPermissionService permissionService;
    @Autowired
    private HzCommonMapper hzCommonMapper;
    @Autowired
    private ISysRoleService sysRoleService;
    @Override
    public HashMap<String, Object> getHzStatInfo() {
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        // 角色集合
        List<SysRole> roles =sysRoleService.selectRolesByUserId(user.getUserId());
        HashMap result = new HashMap<>();
//        Integer clientCount = hzCommonMapper.countClientTotal(loginUser.getUserId(), roles.contains("admin") ? "admin" : roles.stream().findFirst().orElse(null));
//        result.put("clientCount", clientCount);
        return  result;
    }
}
