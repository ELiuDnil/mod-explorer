package cn.selibert.dataProcessor.step;

import cn.selibert.common.util.HashUtil;
import cn.selibert.dataCollector.storage.entity.RawMod;
import cn.selibert.dataProcessor.entity.ModProcessedDocument;
import cn.selibert.dataProcessor.entity.ProcessorContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(110)
public class ProcessedDocMappingStep implements ProcessorStep {

    @Override
    public void process(ProcessorContext context) {
        RawMod mod = context.getRawMod();

        String formattedDescription = context.getAttributes().get(DescriptionFormatStep.ATTR_KEY);
        double score = Math.log(Math.max(mod.getDownloads(), 1));

        ModProcessedDocument document = new ModProcessedDocument();
        document.setUid(mod.getUid());
        document.setModId(mod.getModId());
        document.setName(mod.getName());
        document.setAuthor(mod.getAuthor());
        document.setVersion(mod.getVersion());
        document.setSummary(mod.getSummary());
        document.setCleanedDescription(formattedDescription);
        document.setContentHash(HashUtil.computeHash(mod.getSummary(), formattedDescription));
        document.setPopularityScore(score);
        document.setCategory(mod.getCategory());
        document.setDownloads(mod.getDownloads());
        document.setEndorsements(mod.getEndorsements());
        document.setAdultContent(mod.getAdultContent());
        document.setCreatedAt(mod.getNexusCreatedAt());
        document.setUpdatedAt(mod.getNexusUpdatedAt());

        document.setSearchText(document.getSearchableText());

        context.setModProcessedDocument(document);
    }
}
