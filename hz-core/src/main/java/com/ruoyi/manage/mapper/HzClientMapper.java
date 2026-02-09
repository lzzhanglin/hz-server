package com.ruoyi.manage.mapper;

import com.ruoyi.manage.domain.HzClient;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * HzClient Mapper接口
 * 对应数据库表: hz_hezhi_customer
 */
public interface HzClientMapper {

    /**
     * 插入一条客户记录
     * @param client 客户对象
     * @return 影响的行数
     */
    int insert(HzClient client);

    /**
     * 批量插入客户记录
     * @param clients 客户列表
     * @return 影响的行数
     */
    int batchInsert(@Param("clients") List<HzClient> clients);

    /**
     * 根据ID删除客户记录（逻辑删除）
     * @param id 客户ID
     * @return 影响的行数
     */
    int deleteById(Integer id);

    /**
     * 根据ID批量删除客户记录（逻辑删除）
     * @param ids 客户ID列表
     * @return 影响的行数
     */
    int batchDeleteByIds(@Param("ids") List<Integer> ids);

    /**
     * 根据ID物理删除客户记录
     * @param id 客户ID
     * @return 影响的行数
     */
    int deletePhysicalById(Integer id);

    /**
     * 根据ID批量物理删除客户记录
     * @param ids 客户ID列表
     * @return 影响的行数
     */
    int batchDeletePhysicalByIds(@Param("ids") List<Integer> ids);

    /**
     * 更新客户记录
     * @param client 客户对象
     * @return 影响的行数
     */
    int update(HzClient client);

    /**
     * 根据ID查询客户记录
     * @param id 客户ID
     * @return 客户对象
     */
    HzClient selectById(Integer id);

    /**
     * 根据ID批量查询客户记录
     * @param ids 客户ID列表
     * @return 客户列表
     */
    List<HzClient> selectByIds(@Param("ids") List<Integer> ids);

    /**
     * 通用查询方法 - 根据条件查询客户记录
     * 参数可以为任意字段组合，支持精确查询和模糊查询
     * @param client 查询条件对象，非空字段将作为查询条件
     * @return 客户列表
     */
    List<HzClient> selectByCondition(HzClient client);

    /**
     * 统计客户总数
     * @return 客户总数
     */
    Integer countTotal();

    /**
     * 通用统计方法 - 根据条件统计客户数量
     * 参数可以为任意字段组合，支持精确查询
     * @param client 查询条件对象，非空字段将作为查询条件
     * @return 客户数量
     */
    Integer countByCondition(HzClient client);

    /**
     * 通用分页查询方法 - 根据条件分页查询客户记录
     * 参数可以为任意字段组合，支持精确查询和模糊查询
     * @param client 查询条件对象，非空字段将作为查询条件
     * @param offset 起始位置
     * @param limit 每页数量
     * @return 客户列表
     */
    List<HzClient> selectByConditionWithPage(@Param("client") HzClient client,
                                             @Param("offset") Integer offset,
                                             @Param("limit") Integer limit);
}
