package com.interview.mes.process.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.interview.mes.process.mapper.ProcessMapper;
import com.interview.mes.process.service.ProcessService;
import com.interview.mes.process.vo.ProcessVO;

@Service
public class ProcessServiceImpl implements ProcessService {

    @Autowired
    private ProcessMapper processMapper;

    @Override
    public List<ProcessVO> getProcesses() {
        return processMapper.findAll();
    }

}