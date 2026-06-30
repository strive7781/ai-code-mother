package com.yupi.yuaicodemotherbackend.controller;

import com.yupi.yuaicodemotherbackend.common.BaseResponse;
import com.yupi.yuaicodemotherbackend.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Winter
 * @version 1.0
 * @className yu-ai-code-mother-backend HealthController
 * @Date 2026/6/30 10:35 周二
 * @since 1.0
 **/
//111111
@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping("/")
    public BaseResponse<String> healthCheck() {
        return ResultUtils.success( "ok");
    }
}

