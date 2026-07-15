package cn.selibert.dataProcessor;

import cn.selibert.dataCollector.storage.entity.RawMod;
import cn.selibert.dataCollector.storage.repository.RawModRepository;
import cn.selibert.dataProcessor.processor.ModProcessor;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

@SpringBootTest
public class JSoupTest {

    @Autowired
    private RawModRepository rawModRepository;

    @Test
    void jsoupParseTest(){
        Optional<RawMod> rawMod = rawModRepository.findById(1L);
        System.out.println(Jsoup.parse(rawMod.get().getDescription()).text());
    }


}
