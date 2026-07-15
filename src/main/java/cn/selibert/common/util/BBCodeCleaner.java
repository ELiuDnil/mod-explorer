package cn.selibert.common.util;

import org.springframework.util.StringUtils;

public class BBCodeCleaner {

    public static String clean(String text){
        if (!StringUtils.hasLength(text)){
            return "";
        }

        String result = text;

        result = result.replace("\uFEFF", "")
                .replace("\u200B", "")
                .replace("\u200C", "")
                .replace("\u200D", "");

        // [img]
        result = result.replaceAll("(?is)\\[img].*?\\[/img]", "");

        // [url=URL]text[/url]
        result = result.replaceAll("(?is)\\[url=.*?](.*?)\\[/url]", "$1");

        // [url]URL[/url]
        result = result.replaceAll("(?is)\\[url].*?\\[/url]", "");

        // [*]
        result = result.replace("[*]", "\n- ");

        // [list]
        result = result.replaceAll("(?i)\\[/?list.*?]", "");

        // quote
        result = result.replaceAll("(?i)\\[/?quote.*?]", "");

        // code
        result = result.replaceAll("(?i)\\[/?code.*?]", "");

        // spoiler
        result = result.replaceAll("(?i)\\[/?spoiler.*?]", "");

        // other
        result = result.replaceAll("(?is)\\[[a-z]+(?:=[^\\]]+)?]", "");
        result = result.replaceAll("(?is)\\[/[a-z]+]", "");

        return result.trim();
    }

}
