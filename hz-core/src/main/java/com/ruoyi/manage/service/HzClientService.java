package com.ruoyi.manage.service;

import com.ruoyi.manage.domain.HzClient;

import java.util.List;

public interface HzClientService {

    /**
     * 查询客户信息
     *
     * @param id 客户ID
     * @return 客户信息
     */
    HzClient selectHzClientById(Integer id);

    /**
     * 查询客户列表
     *
     * @param client 客户查询条件
     * @return 客户集合
     */
    List<HzClient> selectHzClientList(HzClient client);

    /**
     * 新增客户
     *
     * @param client 客户信息
     * @return 结果
     */
    int insertHzClient(HzClient client);

    /**
     * 修改客户
     *
     * @param client 客户信息
     * @return 结果
     */
    int updateHzClient(HzClient client);

    /**
     * 批量删除客户（逻辑删除）
     *
     * @param ids 需要删除的客户ID
     * @return 结果
     */
    int deleteHzClientByIds(Integer[] ids);

    /**
     * 删除客户信息（逻辑删除）
     *
     * @param id 客户ID
     * @return 结果
     */
    int deleteHzClientById(Integer id);

    /**
     * 批量物理删除客户
     *
     * @param ids 需要删除的客户ID
     * @return 结果
     */
    int deleteHzClientPhysicalByIds(Integer[] ids);

    /**
     * 物理删除客户信息
     *
     * @param id 客户ID
     * @return 结果
     */
    int deleteHzClientPhysicalById(Integer id);

    /**
     * 批量插入客户
     *
     * @param clients 客户列表
     * @return 结果
     */
    int batchInsertHzClient(List<HzClient> clients);

    /**
     * 根据ID批量查询客户
     *
     * @param ids 客户ID列表
     * @return 客户列表
     */
    List<HzClient> selectHzClientByIds(List<Integer> ids);

    /**
     * 查询客户总数
     *
     * @return 客户总数
     */
    Integer selectHzClientCount();

    /**
     * 根据条件统计客户数量
     *
     * @param client 查询条件
     * @return 客户数量
     */
    Integer selectHzClientCountByCondition(HzClient client);

    /**
     * 分页查询客户列表
     *
     * @param client 查询条件
     * @param offset 起始位置
     * @param limit 每页数量
     * @return 客户列表
     */
    List<HzClient> selectHzClientListByPage(HzClient client, Integer offset, Integer limit);

    /**
     * 获取所有有效的客户
     *
     * @return 客户列表
     */
    List<HzClient> selectAllActiveHzClient();
}
