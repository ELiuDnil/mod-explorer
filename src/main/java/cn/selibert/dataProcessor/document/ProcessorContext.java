package cn.selibert.dataProcessor.document;

import cn.selibert.dataCollector.storage.entity.RawMod;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class ProcessorContext {

    private final RawMod rawMod;

    private final ModProcessedDocument modProcessedDocument;

    private final Map<String, String> attributes = new HashMap<>();

    public ProcessorContext(RawMod rawMod) {
        this.rawMod = rawMod;
        this.modProcessedDocument = new ModProcessedDocument();
    }
}
