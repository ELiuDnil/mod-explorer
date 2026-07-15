package cn.selibert.dataProcessor.step;

import cn.selibert.common.util.BBCodeCleaner;
import cn.selibert.dataCollector.storage.entity.RawMod;
import cn.selibert.dataProcessor.document.ProcessorContext;
import org.jsoup.Jsoup;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(0)
public class DescriptionFormatStep implements ProcessorStep{

    public static final String ATTR_KEY = "formattedDescription";

    @Override
    public void process(ProcessorContext context) {
        RawMod rawMod = context.getRawMod();
        String description = rawMod.getDescription();
        context.getAttributes().put(ATTR_KEY, formatDescription(description));
    }

    private String formatDescription(String text){
        String result = text;
        result = cleanHtml(result);
        result = formatBBCode(result);
        return result;
    }

    private String cleanHtml(String text) {
        return Jsoup.parse(text).text();
    }

    private String formatBBCode(String text){
        return BBCodeCleaner.clean(text);
    }
}
