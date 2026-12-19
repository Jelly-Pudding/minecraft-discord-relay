package com.jellypudding.discordRelay.utils;

public class MarkdownUtil {

    public static String escape(String text) {
        if (text == null) return null;
        return text.replace("\\", "\\\\")
                   .replace("*", "\\*")
                   .replace("_", "\\_")
                   .replace("~", "\\~")
                   .replace("`", "\\`")
                   .replace("|", "\\|")
                   .replace("[", "\\[")
                   .replace("]", "\\]")
                   .replace("#", "\\#")
                   .replace(">", "\\>");
    }
}
