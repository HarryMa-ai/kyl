package com.kyl.websocket;

import com.kyl.constant.UserCacheConstant;
import com.kyl.properties.JwtTokenManagerProperties;
import com.kyl.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import java.util.Map;

@Slf4j
@Component
public class WebSocketInterceptor implements HandshakeInterceptor {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private JwtTokenManagerProperties jwtTokenManagerProperties;

    @Override
    public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response,
                                   WebSocketHandler wsHandler, Map<String, Object> attributes) {
        String query = request.getURI().getQuery();
        if (!StringUtils.hasText(query)) {
            log.warn("WebSocket 握手失败: 缺少 token 参数");
            return false;
        }

        String token = null;
        for (String param : query.split("&")) {
            if (param.startsWith("token=")) {
                token = param.substring(6);
                break;
            }
        }

        if (!StringUtils.hasText(token)) {
            log.warn("WebSocket 握手失败: token 参数为空");
            return false;
        }

        try {
            String jwtTokenKey = UserCacheConstant.JWT_TOKEN + token;
            String jwtToken = redisTemplate.opsForValue().get(jwtTokenKey);
            if (!StringUtils.hasText(jwtToken)) {
                log.warn("WebSocket 握手失败: token 无效或已过期");
                return false;
            }

            Claims claims = JwtUtil.parseJWT(
                    jwtTokenManagerProperties.getBase64EncodedSecretKey(), jwtToken);
            Object userObj = claims.get("userVo");
            if (userObj == null) {
                log.warn("WebSocket 握手失败: JWT 中缺少用户信息");
                return false;
            }

            String userJson = String.valueOf(userObj);
            cn.hutool.json.JSONObject user = new cn.hutool.json.JSONObject(userJson);
            String userId = user.getStr("id");
            attributes.put("userId", userId);
            log.info("WebSocket 握手成功: userId={}", userId);
            return true;
        } catch (Exception e) {
            log.error("WebSocket 握手异常", e);
            return false;
        }
    }

    @Override
    public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response,
                               WebSocketHandler wsHandler, Exception exception) {
    }
}
