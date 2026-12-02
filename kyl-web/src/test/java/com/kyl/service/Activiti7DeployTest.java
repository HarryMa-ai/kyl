package com.kyl.service;


import org.activiti.engine.RepositoryService;
import org.activiti.engine.repository.Deployment;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.annotation.Resource;

/**
 * @author WanJl
 * @version 1.0
 * @title test
 * @description
 * @create 2026/3/22
 */
@SpringBootTest
public class Activiti7DeployTest {
    @Resource
    private RepositoryService repositoryService;

    /**
     * 部署流程
     */
    @Test
    public void deployProcess(){
        String processName = "bpmn/checkIn.bpmn";
        // 创建流程部署对象
        Deployment deployment = repositoryService.createDeployment()    // 创建流程部署对象
                .addClasspathResource(processName)  // 添加流程定义文件
                .name("checkIn")    // 设置流程定义名称
                .deploy();  // 部署流程定义
        System.out.println("流程部署ID：" + deployment.getId());
        System.out.println("流程部署名称：" + deployment.getName());

    }
}
