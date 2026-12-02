package com.kyl.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "在线客服对话请求")
public class CustomerServiceQuestionDto {

    @Schema(description = "用户问题")
    @NotBlank(message = "问题不能为空")
    @Size(max = 2000, message = "问题内容过长，请精简后重试")
    private String question;

    @Schema(description = "用户ID，不传则每次独立对话")
    private String userId;
}
