package com.ruoyi.manage.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * 合志-客户表实体类
 * 对应数据库表: hz_hezhi_customer
 */
public class HzClient extends BaseEntity{
    /**
     * 表ID
     */
    private Integer id;

    /**
     * 销售人员
     */
    private Integer saleId;

    /**
     * 项目经理
     */
    private Integer pmId;

    /**
     * 客户名称
     */
    private String name;

    /**
     * 联系人
     */
    private String contactName;

    /**
     * 联系方式
     */
    private String contactTel;

    /**
     * 邮件
     */
    private String email;

    /**
     * 地址
     */
    private String address;

    /**
     * 客户来源
     */
    private Integer comSource;

    /**
     * 客户行业
     */
    private String comIndustry;

    /**
     * 客户编号
     */
    private String number;

    /**
     * 客户等级
     */
    private Integer comLevel;

    /**
     * 意向产品
     */
    private Integer intendedProduct;

    /**
     * 备注
     */
    private String mark;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态 0无效 1有效
     */
    private Byte status;

    /**
     * 创建人
     */
    private Integer addBy;

    /**
     * 更新人
     */
    private Integer editBy;

    /**
     * 创建时间
     */
    private Date addTime;

    /**
     * 编辑时间
     */
    private Date editTime;

    /**
     * 是否删除
     */
    private Byte isDel;

    /**
     * 申报地区
     */
    private Integer region;

    // 无参构造函数
    public HzClient() {
    }

    // 全参构造函数
    public HzClient(Integer id, Integer saleId, Integer pmId, String name, String contactName,
                    String contactTel, String email, String address, Integer comSource,
                    String comIndustry, String number, Integer comLevel, Integer intendedProduct,
                    String mark, Integer sort, Byte status, Integer addBy, Integer editBy,
                    Date addTime, Date editTime, Byte isDel, Integer region) {
        this.id = id;
        this.saleId = saleId;
        this.pmId = pmId;
        this.name = name;
        this.contactName = contactName;
        this.contactTel = contactTel;
        this.email = email;
        this.address = address;
        this.comSource = comSource;
        this.comIndustry = comIndustry;
        this.number = number;
        this.comLevel = comLevel;
        this.intendedProduct = intendedProduct;
        this.mark = mark;
        this.sort = sort;
        this.status = status;
        this.addBy = addBy;
        this.editBy = editBy;
        this.addTime = addTime;
        this.editTime = editTime;
        this.isDel = isDel;
        this.region = region;
    }

    // Getter和Setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getSaleId() {
        return saleId;
    }

    public void setSaleId(Integer saleId) {
        this.saleId = saleId;
    }

    public Integer getPmId() {
        return pmId;
    }

    public void setPmId(Integer pmId) {
        this.pmId = pmId;
    }
    @NotNull(message = "客户名称不能为空")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactTel() {
        return contactTel;
    }

    public void setContactTel(String contactTel) {
        this.contactTel = contactTel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getComSource() {
        return comSource;
    }

    public void setComSource(Integer comSource) {
        this.comSource = comSource;
    }

    public String getComIndustry() {
        return comIndustry;
    }

    public void setComIndustry(String comIndustry) {
        this.comIndustry = comIndustry;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Integer getComLevel() {
        return comLevel;
    }

    public void setComLevel(Integer comLevel) {
        this.comLevel = comLevel;
    }

    public Integer getIntendedProduct() {
        return intendedProduct;
    }

    public void setIntendedProduct(Integer intendedProduct) {
        this.intendedProduct = intendedProduct;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
    }

    public Integer getAddBy() {
        return addBy;
    }

    public void setAddBy(Integer addBy) {
        this.addBy = addBy;
    }

    public Integer getEditBy() {
        return editBy;
    }

    public void setEditBy(Integer editBy) {
        this.editBy = editBy;
    }

    public Date getAddTime() {
        return addTime;
    }

    public void setAddTime(Date addTime) {
        this.addTime = addTime;
    }

    public Date getEditTime() {
        return editTime;
    }

    public void setEditTime(Date editTime) {
        this.editTime = editTime;
    }

    public Byte getIsDel() {
        return isDel;
    }

    public void setIsDel(Byte isDel) {
        this.isDel = isDel;
    }

    public Integer getRegion() {
        return region;
    }

    public void setRegion(Integer region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return "HzClient{" +
                "id=" + id +
                ", saleId=" + saleId +
                ", pmId=" + pmId +
                ", name='" + name + '\'' +
                ", contactName='" + contactName + '\'' +
                ", contactTel='" + contactTel + '\'' +
                ", email='" + email + '\'' +
                ", address='" + address + '\'' +
                ", comSource=" + comSource +
                ", comIndustry='" + comIndustry + '\'' +
                ", number='" + number + '\'' +
                ", comLevel=" + comLevel +
                ", intendedProduct=" + intendedProduct +
                ", mark='" + mark + '\'' +
                ", sort=" + sort +
                ", status=" + status +
                ", addBy=" + addBy +
                ", editBy=" + editBy +
                ", addTime=" + addTime +
                ", editTime=" + editTime +
                ", isDel=" + isDel +
                ", region=" + region +
                '}';
    }
}
