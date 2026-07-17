package cn.selibert.dataProcessor;

import cn.selibert.dataCollector.storage.entity.RawMod;
import cn.selibert.dataCollector.storage.repository.RawModRepository;
import cn.selibert.dataProcessor.entity.BulkResult;
import cn.selibert.dataProcessor.entity.ModDocument;
import cn.selibert.dataProcessor.entity.ProcessorContext;
import cn.selibert.dataProcessor.mapper.ModDocumentMapper;
import cn.selibert.dataProcessor.processor.ModProcessor;
import cn.selibert.dataProcessor.repository.ModDocumentRepository;
import cn.selibert.dataProcessor.service.DataProcessorService;
import co.elastic.clients.elasticsearch.core.BulkResponse;
import co.elastic.clients.elasticsearch.core.GetResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.List;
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
        modProcessor.process(processorContext);
        System.out.println(processorContext.getModProcessedDocument());
    }

    @Autowired
    private DataProcessorService dataProcessorService;

    @Autowired
    private ModDocumentMapper modDocumentMapper;

    @Test
    void saveToES(){
        Optional<RawMod> rawMod = rawModRepository.findById(1L);
//        dataProcessorService.save(rawMod.get());
    }

    @Test
    @Transactional
    @Rollback(value = false)
    void bulkToES(){
        List<RawMod> allById = rawModRepository.findAllById(List.of(1L, 2L, 3L));
        List<ModDocument> modDocumentList = allById.stream()
                .map(ProcessorContext::new)
                .peek(i -> modProcessor.process(i))
                .map(i -> modDocumentMapper.toDocument(i.getModProcessedDocument()))
                .toList();
        BulkResult result = modDocumentRepository.bulk(modDocumentList);
        rawModRepository.batchSetProcessStatus(result.getSuccessIds(), RawMod.ProcessStatus.PROCESSED);
        rawModRepository.batchSetProcessStatus(result.getFailures().stream().map(BulkResult.BulkFailure::getId).toList(), RawMod.ProcessStatus.FAILED);
    }

    @Autowired
    private ModDocumentRepository modDocumentRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getDataFromES() throws JsonProcessingException {
        String id = "5596342386689";
        GetResponse<ModDocument> resp = modDocumentRepository.getById(id);
        String json = objectMapper.writeValueAsString(resp.source());
        System.out.println(json.length());
        System.out.println(json.getBytes(StandardCharsets.UTF_8).length);
    }
}
