package cn.selibert.dataProcessor.mapper;

import cn.selibert.dataProcessor.entity.ModDocument;
import cn.selibert.dataProcessor.entity.ModProcessedDocument;
import org.springframework.stereotype.Component;

@Component
public class ModDocumentMapper {

    public ModDocument toDocument(ModProcessedDocument processedDocument){
        return ModDocument.builder()
                .id(Long.parseLong(processedDocument.getUid()))
                .name(processedDocument.getName())
                .summary(processedDocument.getSummary())
                .description(processedDocument.getCleanedDescription())
                .author(processedDocument.getAuthor())
                .searchText(processedDocument.getSearchText())
                .category(processedDocument.getCategory())
                .tags(processedDocument.getTags())
                .adultContent(processedDocument.getAdultContent())
                .downloads(processedDocument.getDownloads())
                .endorsement(processedDocument.getEndorsements())
                .popularityScore(processedDocument.getPopularityScore())
                .contentHash(processedDocument.getContentHash())
                .updateAt(processedDocument.getUpdatedAt())
                .build();
    }

}
