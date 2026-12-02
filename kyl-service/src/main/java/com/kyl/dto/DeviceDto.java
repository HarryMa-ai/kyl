package com.kyl.dto;

import com.aliyun.iot20180120.models.RegisterDeviceRequest;
import com.aliyun.tea.NameInMap;
import com.kyl.base.BaseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "前端传入的参数对象")
public class DeviceDto extends BaseDto {

    @Schema(description = "注册参数")
    RegisterDeviceRequest registerDeviceRequest;

    @NameInMap("IotId")
    public String iotId;

    @NameInMap("Nickname")
    public String nickname;

    @NameInMap("ProductKey")
    public String productKey;

    @Schema(description = "产品名称")
    private String productName;

    @Schema(description = "位置名称回显字段")
    private String deviceDescription;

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
}
