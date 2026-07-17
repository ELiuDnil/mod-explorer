package cn.selibert.dataProcessor.controller;

import cn.selibert.dataProcessor.service.DataProcessorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/dataProcessor")
@RequiredArgsConstructor
public class DataProcessorController {

    private final DataProcessorService dataProcessorService;

    @GetMapping("/triggerSyncHistoricalData2ES")
    public String triggerSyncHistoricalData2ES(){
        dataProcessorService.syncHistoricalData2ES();
        return "同步完成!";
    }

}
