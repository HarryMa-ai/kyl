package com.kyl.config;


import com.kyl.properties.SecurityConfigProperties;
import com.kyl.security.JwtAuthorizationManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

import static org.springframework.security.config.Customizer.withDefaults;


/**
 * @author WanJl
 * @version 1.0
 * @title SecurityConfig
 * @description SpringSecurity的配置类
 * @create 2026/1/26
 */
@Configuration
public class SecurityConfig {
    @Autowired
    JwtAuthorizationManager jwtAuthorizationManager;
    @Autowired
    SecurityConfigProperties securityConfigProperties;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        //要忽略的地址列表
        List<String> ignoreUrl = securityConfigProperties.getIgnoreUrl();
        //配置请求授权规则，允许所有用户访问登录接口
        http.authorizeHttpRequests()
                //忽略路径--把要忽略的路径List转换为String类型数组，并且指定长度
                .antMatchers(ignoreUrl.toArray(new String[ignoreUrl.size()])).permitAll() //放行路径
                .anyRequest().access(jwtAuthorizationManager);   //设置自定义授权管理器


        //关闭session
        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        //关闭缓存
        http.headers().cacheControl().disable();
        //禁用CSRF防护
        http.csrf().disable();
        //返回
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        //修改密码的编码方式
        return new BCryptPasswordEncoder();
    }


    /**
     * 配置并返回认证管理器
     * @param configuration
     * @return
     * @throws Exception
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

}