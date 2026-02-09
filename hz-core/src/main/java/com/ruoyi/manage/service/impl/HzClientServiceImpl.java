package com.ruoyi.manage.service.impl;

import com.ruoyi.manage.domain.HzClient;
import com.ruoyi.manage.mapper.HzClientMapper;
import com.ruoyi.manage.service.HzClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class HzClientServiceImpl implements HzClientService {

    @Autowired
    private HzClientMapper hzClientMapper;



    /**
     * 查询客户信息
     *
     * @param id 客户ID
     * @return 客户信息
     */
    @Override
    public HzClient selectHzClientById(Integer id) {
        return hzClientMapper.selectById(id);
    }

    /**
     * 查询客户列表
     *
     * @param client 客户查询条件
     * @return 客户集合
     */
    @Override
    public List<HzClient> selectHzClientList(HzClient client) {
        return hzClientMapper.selectByCondition(client);
    }

    /**
     * 新增客户
     *
     * @param client 客户信息
     * @return 结果
     */
    @Override
    public int insertHzClient(HzClient client) {
        // 设置默认值
        if (client.getSort() == null) {
            client.setSort(0);
        }
        if (client.getStatus() == null) {
            client.setStatus((byte) 1); // 默认有效
        }
        if (client.getIsDel() == null) {
            client.setIsDel((byte) 0); // 默认未删除
        }

        return hzClientMapper.insert(client);
    }

    /**
     * 修改客户
     *
     * @param client 客户信息
     * @return 结果
     */
    @Override
    public int updateHzClient(HzClient client) {
        return hzClientMapper.update(client);
    }

    /**
     * 批量删除客户（逻辑删除）
     *
     * @param ids 需要删除的客户ID
     * @return 结果
     */
    @Override
    public int deleteHzClientByIds(Integer[] ids) {
        if (ids == null || ids.length == 0) {
            return 0;
        }

        List<Integer> idList = Arrays.asList(ids);
        return hzClientMapper.batchDeleteByIds(idList);
    }

    /**
     * 删除客户信息（逻辑删除）
     *
     * @param id 客户ID
     * @return 结果
     */
    @Override
    public int deleteHzClientById(Integer id) {
        return hzClientMapper.deleteById(id);
    }

    /**
     * 批量物理删除客户
     *
     * @param ids 需要删除的客户ID
     * @return 结果
     */
    @Override
    public int deleteHzClientPhysicalByIds(Integer[] ids) {
        if (ids == null || ids.length == 0) {
            return 0;
        }

        List<Integer> idList = Arrays.asList(ids);
        return hzClientMapper.batchDeletePhysicalByIds(idList);
    }

    /**
     * 物理删除客户信息
     *
     * @param id 客户ID
     * @return 结果
     */
    @Override
    public int deleteHzClientPhysicalById(Integer id) {
        return hzClientMapper.deletePhysicalById(id);
    }

    /**
     * 批量插入客户
     *
     * @param clients 客户列表
     * @return 结果
     */
    @Override
    public int batchInsertHzClient(List<HzClient> clients) {
        if (clients == null || clients.isEmpty()) {
            return 0;
        }

        // 为批量插入的数据设置默认值
        for (HzClient client : clients) {
            if (client.getSort() == null) {
                client.setSort(0);
            }
            if (client.getStatus() == null) {
                client.setStatus((byte) 1);
            }
            if (client.getIsDel() == null) {
                client.setIsDel((byte) 0);
            }
        }

        return hzClientMapper.batchInsert(clients);
    }

    /**
     * 根据ID批量查询客户
     *
     * @param ids 客户ID列表
     * @return 客户列表
     */
    @Override
    public List<HzClient> selectHzClientByIds(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return new ArrayList<>();
        }
        return hzClientMapper.selectByIds(ids);
    }

    /**
     * 查询客户总数
     *
     * @return 客户总数
     */
    @Override
    public Integer selectHzClientCount() {
        return hzClientMapper.countTotal();
    }

    /**
     * 根据条件统计客户数量
     *
     * @param client 查询条件
     * @return 客户数量
     */
    @Override
    public Integer selectHzClientCountByCondition(HzClient client) {
        return hzClientMapper.countByCondition(client);
    }

    /**
     * 分页查询客户列表
     *
     * @param client 查询条件
     * @param offset 起始位置
     * @param limit 每页数量
     * @return 客户列表
     */
    @Override
    public List<HzClient> selectHzClientListByPage(HzClient client, Integer offset, Integer limit) {
        // 参数校验
        if (offset == null || offset < 0) {
            offset = 0;
        }
        if (limit == null || limit <= 0) {
            limit = 10; // 默认每页10条
        }

        return hzClientMapper.selectByConditionWithPage(client, offset, limit);
    }

    /**
     * 获取所有有效的客户
     *
     * @return 客户列表
     */
    @Override
    public List<HzClient> selectAllActiveHzClient() {
        HzClient condition = new HzClient();
        condition.setStatus((byte) 1); // 状态为有效
        condition.setIsDel((byte) 0);  // 未删除

        return hzClientMapper.selectByCondition(condition);
    }
}
