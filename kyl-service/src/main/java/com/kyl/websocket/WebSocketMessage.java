package com.kyl.websocket;

import cn.hutool.json.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WebSocketMessage {
    private String type;
    private Object data;
    private Long timestamp;

    public static WebSocketMessage of(String type, Object data) {
        return new WebSocketMessage(type, data, System.currentTimeMillis());
    }

    public static WebSocketMessage alarm(Object data) {
        return of("device_alarm", data);
    }

    public static WebSocketMessage task(Object data) {
        return of("new_task", data);
    }

    public static WebSocketMessage checkinStatus(Object data) {
        return of("checkin_status", data);
    }

    public String toJson() {
        return JSONUtil.toJsonStr(this);
    }
}
