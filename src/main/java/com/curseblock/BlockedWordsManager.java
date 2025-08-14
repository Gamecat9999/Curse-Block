package com.curseblock;

import java.util.HashSet;
import java.util.Set;

public class BlockedWordsManager {
    private final Set<String> blockedWords = new HashSet<>();

    public BlockedWordsManager() {
        loadDefaultWords();
    }

    private void loadDefaultWords() {
    String[] defaults = {
        "fuck", "f*ck", "f@ck", "f#ck", "fuk", "fck",
        "shit", "sh*t", "sh!t", "sh1t",
        "bitch", "b!tch", "biatch",
        "asshole", "a**hole", "a$$hole", "ass", "a$s", "a55",
        "damn", "d@mn", "d4mn",
        "cunt", "c*nt", "cu*t",
        "dick", "d!ck", "di*k"
    };
    for (String word : defaults) {
        blockedWords.add(word.toLowerCase());
    }
}

    public boolean isBlocked(String message) {
        String lower = message.toLowerCase();
        for (String word : blockedWords) {
            if (lower.contains(word)) return true;
        }
        return false;
    }

    public void addWord(String word) {
        blockedWords.add(word.toLowerCase());
    }

    public void removeWord(String word) {
        blockedWords.remove(word.toLowerCase());
    }
}