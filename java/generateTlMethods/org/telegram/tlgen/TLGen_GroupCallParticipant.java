// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_GroupCallParticipant extends TLObject {
    public int flags;
    public boolean muted;
    public boolean left;
    public boolean can_self_unmute;
    public boolean just_joined;
    public boolean versioned;
    public boolean min;
    public boolean muted_by_you;
    public boolean volume_by_admin;
    public boolean self;
    public boolean video_joined;
    public TLGen_Peer peer;
    public int date;
    public int active_date;
    public int source;
    public int volume;
    public String about;
    public long raise_hand_rating;
    public TLGen_GroupCallParticipantVideo video;
    public TLGen_GroupCallParticipantVideo presentation;
    public long paid_stars_total;
    public long lastSpeakTime;
    public float amplitude;
    public boolean hasVoice;
    public boolean hasVoiceDelayed;
    public long lastVoiceUpdateTime;
    public long lastActiveDate;
    public long lastVisibleDate;
    public int lastTypingDate;
    public long lastRaiseHandDate;
    public String videoEndpoint;
    public String presentationEndpoint;
    public int videoIndex;
    public int hasPresentationFrame;
    public int hasCameraFrame;

    public static TLGen_GroupCallParticipant TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("GroupCallParticipant", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_GroupCallParticipant fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_GroupCallParticipant_groupCallParticipant.constructor:
                return new TLGen_GroupCallParticipant_groupCallParticipant();
            case TLGen_GroupCallParticipant_groupCallParticipant_layer216.constructor:
                return new TLGen_GroupCallParticipant_groupCallParticipant_layer216();
        }
        return null;
    }
}
