package com.kyl.vo;

import com.aliyun.tea.NameInMap;
import com.kyl.base.BaseVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class DeviceVo extends BaseVo {

    @Schema(description = "位置类型")
    Integer locationType;

    @Schema(description = "绑定位置")
    Long bindingLocation;

    @Schema(description = "设备名称")
    String deviceName;

    @Schema(description = "物理位置类型")
    Integer physicalLocationType;

    @Schema(description = "设备ID")
    String deviceId;

    @Schema(description = "位置名称回显字段")
    private String deviceDescription;

    @Schema(description = "设备密钥")
    @NameInMap("DeviceSecret")
    public String deviceSecret;


    @NameInMap("FirmwareVersion")
    @Schema(description = "固件版本")
    public String firmwareVersion;

    @NameInMap("GmtActive")
    @Schema(description = "激活时间")
    public String gmtActive;

    @NameInMap("GmtCreate")
    @Schema(description = "创建时间")
    public String gmtCreate;

    @NameInMap("GmtOnline")
    @Schema(description = "上线时间")
    public String gmtOnline;

    @NameInMap("IotId")
    @Schema(description = "设备ID")
    public String iotId;

    @NameInMap("IpAddress")
    @Schema(description = "设备IP地址")
    public String ipAddress;

    @Schema(description = "设备备注名称")
    @NameInMap("Nickname")
    public String nickname;

    @NameInMap("NodeType")
    @Schema(description = "设备类型")
    public Integer nodeType;

    @NameInMap("Owner")
    @Schema(description = "设备是否属于当前用户")
    public Boolean owner;

    @Schema(description = "产品key")
    @NameInMap("ProductKey")
    public String productKey;

    @Schema(description = "产品名称")
    @NameInMap("ProductName")
    public String productName;

    @NameInMap("Region")
    @Schema(description = "设备所属区域")
    public String region;

    @NameInMap("Status")
    @Schema(description = "设备状态")
    public String status;

    @NameInMap("UtcActive")
    @Schema(description = "UTC时间")
    public String utcActive;

    @NameInMap("UtcCreate")
    @Schema(description = "UTC时间")
    public String utcCreate;

    @NameInMap("UtcOnline")
    @Schema(description = "上线时间")
    public String utcOnline;

    private List<DeviceDataVo> deviceDataVos;
}
