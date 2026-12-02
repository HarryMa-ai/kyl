package com.kyl.entity;

import com.aliyun.tea.NameInMap;
import com.kyl.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "对应数据库中设备表结构")
public class Device extends BaseEntity {

    /**
     * 设备ID
     */
    @Schema(description = "设备ID")
    private String deviceId;

    /**
     * 绑定位置
     */
    @Schema(description = "绑定位置")
    private String bindingLocation;

    /**
     * 位置类型 0 老人 1位置
     */
    @Schema(description = "位置类型 0 老人 1位置")
    private Integer locationType;

    /**
     * 物理位置类型 0楼层 1房间 2床位
     */
    @Schema(description = "物理位置类型 0楼层 1房间 2床位")
    private Integer physicalLocationType;

    /**
     * 设备名称
     */
    @Schema(description = "设备名称")
    private String deviceName;

    /**
     * 位置备注
     */
    @Schema(description = "位置备注")
    private String deviceDescription;

    /**
     * 是否删除
     */
    @Schema(description = "是否删除")
    private Boolean isDeleted;

    /**
     * 备注名称
     */
    @Schema(description = "备注名称")
    private String noteName;

    /**
     * 产品key
     */
    @Schema(description = "产品key")
    private String productId;


    @Schema(description = "产品名称")
    @NameInMap("ProductName")
    public String productName;



}