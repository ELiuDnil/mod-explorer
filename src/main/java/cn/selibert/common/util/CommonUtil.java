package cn.selibert.common.util;

public class CommonUtil {

    public static String normalize(String text) {

        return text
                .replaceAll("\\(.*?\\)", "")
                .replace(",", "")
                .replace(";", "")
                .trim();
    }

}
