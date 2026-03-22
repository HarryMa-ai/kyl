package com.kyl.entity;

import com.aliyun.tea.NameInMap;
import com.kyl.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "设备实体类", description = "对应数据库中设备表结构")
public class Device extends BaseEntity {

    /**
     * 设备ID
     */
    @ApiModelProperty(value = "设备ID")
    private String deviceId;

    /**
     * 绑定位置
     */
    @ApiModelProperty(value = "绑定位置")
    private String bindingLocation;

    /**
     * 位置类型 0 老人 1位置
     */
    @ApiModelProperty(value = "位置类型 0 老人 1位置")
    private Integer locationType;

    /**
     * 物理位置类型 0楼层 1房间 2床位
     */
    @ApiModelProperty(value = "物理位置类型 0楼层 1房间 2床位")
    private Integer physicalLocationType;

    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称")
    private String deviceName;

    /**
     * 位置备注
     */
    @ApiModelProperty(value = "位置备注")
    private String deviceDescription;

    /**
     * 是否删除
     */
    @ApiModelProperty(value = "是否删除")
    private Boolean isDeleted;

    /**
     * 备注名称
     */
    @ApiModelProperty(value = "备注名称")
    private String noteName;

    /**
     * 产品key
     */
    @ApiModelProperty(value = "产品key")
    private String productId;


    @ApiModelProperty(value = "产品名称")
    @NameInMap("ProductName")
    public String productName;



}