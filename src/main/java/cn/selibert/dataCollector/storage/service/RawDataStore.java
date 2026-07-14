package cn.selibert.dataCollector.storage.service;

import cn.selibert.dataCollector.client.graphql.ModsQueryResult;
import cn.selibert.dataCollector.storage.entity.RawMod;
import cn.selibert.dataCollector.storage.repository.RawModRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;

@Service
@Slf4j
@RequiredArgsConstructor
public class RawDataStore {

    private final RawModRepository rawModRepository;
    private final ObjectMapper objectMapper;

    public void save(ModsQueryResult.ModDTO dto){
        String newHash = computeHash(dto.getSummary(), dto.getDescription());
        RawMod db = rawModRepository.findById(dto.getModId()).orElse(null);
        if (db != null && newHash.equals(db.getContentHash())){
            db.setDownloads(dto.getDownloads());
            db.setEndorsements(dto.getEndorsements());
            db.setFetchedAt(Instant.now());
            rawModRepository.save(db);
            return;
        }

        RawMod entity = new RawMod();
        entity.setModId(dto.getModId());
        entity.setUid(dto.getUid());
        entity.setName(dto.getName());
        entity.setSummary(dto.getSummary());
        entity.setDescription(dto.getDescription());
        entity.setVersion(dto.getVersion());
        entity.setAuthor(dto.getAuthor());
        entity.setDownloads(dto.getDownloads());
        entity.setEndorsements(dto.getEndorsements());
        entity.setStatus(dto.getStatus());
        entity.setAdultContent(dto.getAdultContent());
        entity.setNexusCreatedAt(dto.getCreatedAt());
        entity.setNexusUpdatedAt(dto.getUpdatedAt());
        entity.setPictureUrl(dto.getPictureUrl());
        entity.setCategory(dto.getCategory());
        entity.setContentHash(newHash);
        entity.setRawJson(toJson(dto));
        entity.setFetchedAt(Instant.now());
        entity.setProcessStatus(RawMod.ProcessStatus.PENDING);
        rawModRepository.save(entity);
    }

    private String computeHash(String summary, String description){
        try {
            String content = (summary == null ? "" : summary) + "|" + (description == null ? "" : description);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] digest = messageDigest.digest(content.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("计算内容 hash 失败", e);
        }
    }

    private String toJson(Object obj){
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            log.warn("原始数据序列化失败, modId = {}", e.getMessage());
            return null;
        }
    }

}
