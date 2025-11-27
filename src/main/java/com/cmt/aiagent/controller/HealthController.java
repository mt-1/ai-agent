package com.cmt.aiagent.controller;

import com.cmt.aiagent.common.BaseResponse;
import com.cmt.aiagent.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping("/")
    public BaseResponse<String> healthChek(){
        return ResultUtils.success("ok");
    }
}
