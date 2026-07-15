package cn.selibert.dataProcessor.step;

import cn.selibert.dataProcessor.document.ProcessorContext;

public interface ProcessorStep {

    default boolean enabled(){
        return true;
    }

    void process(ProcessorContext context);

}
