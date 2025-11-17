package com.bensiebert.saveworld.genl;


import java.util.HashMap;

public class Parser {

    public static HashMap<String, String> parse(String args[]) {
        HashMap<String, String> parsed = new HashMap<>();
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if (arg.startsWith("--")) {
                String key = arg.substring(2);
                String value = "";
                if (key.contains("=")) {
                    String[] parts = key.split("=");
                    key = parts[0];
                    value = parts[1];
                } else {
                    if (i + 1 < args.length) {
                        String next = args[i + 1];
                        if (!next.startsWith("--")) {
                            value = next;
                            i++;
                        }
                    }
                }
                parsed.put(key, value);
            }
        }
        return parsed;
    }

}
