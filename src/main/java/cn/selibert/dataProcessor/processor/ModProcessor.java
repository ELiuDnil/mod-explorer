package cn.selibert.dataProcessor.processor;

import cn.selibert.dataCollector.storage.entity.RawMod;
import cn.selibert.dataProcessor.document.ModProcessedDocument;
import cn.selibert.dataProcessor.document.ProcessorContext;
import cn.selibert.dataProcessor.step.ProcessStepPipeline;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ModProcessor {

    private final ProcessStepPipeline processStepPipeline;

    public void process(ProcessorContext processorContext){
        processStepPipeline.process(processorContext);
    }
}
