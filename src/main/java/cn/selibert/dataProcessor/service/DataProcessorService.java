package cn.selibert.dataProcessor.service;

import cn.selibert.dataCollector.storage.entity.RawMod;
import cn.selibert.dataCollector.storage.repository.RawModRepository;
import cn.selibert.dataProcessor.entity.ModDocument;
import cn.selibert.dataProcessor.entity.ProcessorContext;
import cn.selibert.dataProcessor.mapper.ModDocumentMapper;
import cn.selibert.dataProcessor.processor.ModProcessor;
import cn.selibert.dataProcessor.repository.ModDocumentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class DataProcessorService {

    private final RawModRepository rawModRepository;
    private final ModProcessor modProcessor;
    private final ModDocumentMapper documentMapper;
    private final ModDocumentRepository modDocumentRepository;

    public void save(RawMod rawMod){
        ProcessorContext processorContext = new ProcessorContext(rawMod);
        modProcessor.process(processorContext);
        ModDocument document = documentMapper.toDocument(processorContext.getModProcessedDocument());
        modDocumentRepository.save(document);
    }

}
