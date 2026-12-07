package com.wbu.coffee.common;

public class JsonUtil {
    public static String escape(String s){
        if(s==null) return "";
        return s.replace("\\","\\\\")
                .replace("\"","\\\"")
                .replace("\n","\\n")
                .replace("\r","\\r");
    }

    public static String extractContent(String json){
        String mark = "\"content\":\"";
        int idx = json.indexOf(mark);
        if(idx<0) return "";
        int start = idx+mark.length();
        int end = start;
        while(end<json.length()){
            char c = json.charAt(end);
            if(c=='"' && json.charAt(end-1)!='\\') break;
            end++;
        }
        String raw = json.substring(start,end);
        return raw.replace("\\n","\n").replace("\\\"","\"");
    }
}
