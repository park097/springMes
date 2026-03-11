package com.interview.mes.process.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.interview.mes.process.service.ProcessService;
import com.interview.mes.process.vo.ProcessVO;

@RestController
@RequestMapping("/api/processes")
public class ProcessController {

    @Autowired
    private ProcessService processService;

    @GetMapping
    public List<ProcessVO> getProcesses() {
        return processService.getProcesses();
    }

}