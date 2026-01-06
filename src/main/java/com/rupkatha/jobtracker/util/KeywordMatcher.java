package com.rupkatha.jobtracker.util;

import java.util.*;
import java.util.stream.Collectors;

public class KeywordMatcher {

    public static Map<String, Object> match(String resumeText, String jdText) {

        Set<String> resumeWords = tokenize(resumeText);
        Set<String> jdWords = tokenize(jdText);

        Set<String> matched = jdWords.stream()
                .filter(resumeWords::contains)
                .collect(Collectors.toSet());

        Set<String> missing = jdWords.stream()
                .filter(w -> !resumeWords.contains(w))
                .collect(Collectors.toSet());

        double score = jdWords.isEmpty()
                ? 0
                : (matched.size() * 100.0) / jdWords.size();

        Map<String, Object> result = new HashMap<>();
        result.put("score", Math.round(score));
        result.put("matched", matched);
        result.put("missing", missing);

        return result;
    }

    private static Set<String> tokenize(String text) {
        return Arrays.stream(text.toLowerCase().split("\\W+"))
                .filter(w -> w.length() > 2)
                .collect(Collectors.toSet());
    }
}
