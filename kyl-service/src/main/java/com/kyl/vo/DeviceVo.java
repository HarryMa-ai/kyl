package com.kyl.vo;

import com.aliyun.tea.NameInMap;
import com.kyl.base.BaseVo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class DeviceVo extends BaseVo {

    @ApiModelProperty(value = "位置类型")
    Integer locationType;

    @ApiModelProperty(value = "绑定位置")
    Long bindingLocation;

    @ApiModelProperty(value = "设备名称")
    String deviceName;

    @ApiModelProperty(value = "物理位置类型")
    Integer physicalLocationType;

    @ApiModelProperty(value = "设备ID")
    String deviceId;

    @ApiModelProperty(value = "位置名称回显字段")
    private String deviceDescription;

    @ApiModelProperty(value = "设备密钥")
    @NameInMap("DeviceSecret")
    public String deviceSecret;


    @NameInMap("FirmwareVersion")
    @ApiModelProperty(value = "固件版本")
    public String firmwareVersion;

    @NameInMap("GmtActive")
    @ApiModelProperty(value = "激活时间")
    public String gmtActive;

    @NameInMap("GmtCreate")
    @ApiModelProperty(value = "创建时间")
    public String gmtCreate;

    @NameInMap("GmtOnline")
    @ApiModelProperty(value = "上线时间")
    public String gmtOnline;

    @NameInMap("IotId")
    @ApiModelProperty(value = "设备ID")
    public String iotId;

    @NameInMap("IpAddress")
    @ApiModelProperty(value = "设备IP地址")
    public String ipAddress;

    @ApiModelProperty(value = "设备备注名称")
    @NameInMap("Nickname")
    public String nickname;

    @NameInMap("NodeType")
    @ApiModelProperty(value = "设备类型")
    public Integer nodeType;

    @NameInMap("Owner")
    @ApiModelProperty(value = "设备是否属于当前用户")
    public Boolean owner;

    @ApiModelProperty(value = "产品key")
    @NameInMap("ProductKey")
    public String productKey;

    @ApiModelProperty(value = "产品名称")
    @NameInMap("ProductName")
    public String productName;

    @NameInMap("Region")
    @ApiModelProperty(value = "设备所属区域")
    public String region;

    @NameInMap("Status")
    @ApiModelProperty(value = "设备状态")
    public String status;

    @NameInMap("UtcActive")
    @ApiModelProperty(value = "UTC时间")
    public String utcActive;

    @NameInMap("UtcCreate")
    @ApiModelProperty(value = "UTC时间")
    public String utcCreate;

    @NameInMap("UtcOnline")
    @ApiModelProperty(value = "上线时间")
    public String utcOnline;

    private List<DeviceDataVo> deviceDataVos;
}
