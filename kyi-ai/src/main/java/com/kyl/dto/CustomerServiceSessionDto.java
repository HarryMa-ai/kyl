package com.kyl.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "清空客服会话请求")
public class CustomerServiceSessionDto {

    @Schema(description = "用户ID")
    @NotBlank(message = "用户ID不能为空")
    private String userId;
}
