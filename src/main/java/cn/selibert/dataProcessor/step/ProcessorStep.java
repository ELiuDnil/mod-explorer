package cn.selibert.dataProcessor.step;

import cn.selibert.dataProcessor.entity.ProcessorContext;

public interface ProcessorStep {

    default boolean enabled(){
        return true;
    }

    void process(ProcessorContext context);

}
