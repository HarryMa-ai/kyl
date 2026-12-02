package com.kyl.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "在线客服回复")
public class CustomerServiceReplyVo {

    @Schema(description = "客服回答")
    private String answer;

    @Schema(description = "用户ID")
    private String userId;

    @Schema(description = "回复时间")
    private LocalDateTime replyTime;
}
