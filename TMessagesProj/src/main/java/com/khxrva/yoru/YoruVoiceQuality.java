package com.khxrva.yoru;

import xyz.nextalone.nagram.NaConfig;

public final class YoruVoiceQuality {

    private YoruVoiceQuality() {
    }

    public static int bitrate() {
        return switch (NaConfig.INSTANCE.getVoiceQuality().Int()) {
            case 1 -> 64 * 1024;
            case 2 -> 128 * 1024;
            default -> 0;
        };
    }
}
