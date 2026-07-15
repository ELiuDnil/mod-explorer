package cn.selibert.dataProcessor.step;

import cn.selibert.common.util.CommonUtil;
import cn.selibert.dataProcessor.document.ProcessorContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@Order(100)
public class DependencyExtractStep implements ProcessorStep {

    /**
     * 正则提取的方案效果不是很好
     * 目前先关掉这个step，后续添加字典后再优化正则效果
     */
    @Override
    public boolean enabled() {
        return false;
    }

    private static final List<Pattern> PATTERNS = List.of(
            Pattern.compile("(?i)requires?\\s+([^\\.\\n]+)"),

            Pattern.compile("(?i)need(?:s)?\\s+([^\\.\\n]+)"),

            Pattern.compile("(?i)dependency:?\\s*([^\\.\\n]+)"),

            Pattern.compile("(?i)recommend:?\\s*([^\\.\\n]+)")
    );

    @Override
    public void process(ProcessorContext context) {
        String formattedDescription = context.getAttributes().get(DescriptionFormatStep.ATTR_KEY);
        if (!StringUtils.hasLength(formattedDescription)){
            return;
        }
        Set<String> results = new LinkedHashSet<>();
        for (Pattern pattern : PATTERNS) {
            Matcher matcher = pattern.matcher(formattedDescription);
            while (matcher.find()){
                String res = matcher.group(1);
                res = CommonUtil.normalize(res);
                if (StringUtils.hasLength(res))
                    results.add(res);
            }
        }

        context.getModProcessedDocument().setDependencies(new ArrayList<>(results));
    }
}
