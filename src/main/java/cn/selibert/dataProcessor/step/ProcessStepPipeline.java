package cn.selibert.dataProcessor.step;

import cn.selibert.dataProcessor.document.ProcessorContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProcessStepPipeline {

    private final List<ProcessorStep> steps;

    public void process(ProcessorContext processorContext){
        for (ProcessorStep step : steps) {
            if (!step.enabled()){
                continue;
            }

            long start = System.currentTimeMillis();
            step.process(processorContext);
            long end = System.currentTimeMillis();
            log.info("{} cost {} ms", step.getClass().getSimpleName(), end - start);
        }
    }
}
