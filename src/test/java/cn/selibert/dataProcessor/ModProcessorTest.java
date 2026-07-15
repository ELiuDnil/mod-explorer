package cn.selibert.dataProcessor;

import cn.selibert.dataCollector.storage.entity.RawMod;
import cn.selibert.dataCollector.storage.repository.RawModRepository;
import cn.selibert.dataProcessor.document.ProcessorContext;
import cn.selibert.dataProcessor.processor.ModProcessor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

@SpringBootTest
public class ModProcessorTest {

    @Autowired
    private RawModRepository rawModRepository;

    @Autowired
    private ModProcessor modProcessor;

    @Test
    void processTest(){
        Optional<RawMod> rawMod = rawModRepository.findById(1L);
        ProcessorContext processorContext = new ProcessorContext(rawMod.get());
        System.out.println(processorContext.getModProcessedDocument());
    }

}
