package com.example.merge;

import java.util.LinkedHashMap;
import java.util.Map;

/** Display catalogue only; listed game options are not applied to game binaries. */
public final class FeatureEditor {
    private FeatureEditor() { }
    public static Map<String, String[]> getGroups() {
        Map<String, String[]> groups = new LinkedHashMap<>();
        groups.put("GAMEPLAY", new String[] {"Alley-Oop", "Self Alley-Oop", "Dunk Animations"});
        groups.put("PRESENTATION", new String[] {"Court Director", "Replay Camera", "Jersey Preview"});
        groups.put("PERFORMANCE", new String[] {"60 FPS", "90 FPS", "120 FPS"});
        return groups;
    }
}
