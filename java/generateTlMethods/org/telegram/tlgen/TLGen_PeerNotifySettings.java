// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_PeerNotifySettings extends TLObject {
    public int flags;
    public boolean show_previews;
    public boolean silent;
    public int mute_until;
    public TLGen_NotificationSound ios_sound;
    public TLGen_NotificationSound android_sound;
    public TLGen_NotificationSound other_sound;
    public boolean stories_muted;
    public boolean stories_hide_sender;
    public TLGen_NotificationSound stories_ios_sound;
    public TLGen_NotificationSound stories_android_sound;
    public TLGen_NotificationSound stories_other_sound;

    public static TLGen_PeerNotifySettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PeerNotifySettings", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PeerNotifySettings fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PeerNotifySettings_peerNotifySettings.constructor:
                return new TLGen_PeerNotifySettings_peerNotifySettings();
            case TLGen_PeerNotifySettings_peerNotifySettings_layer159.constructor:
                return new TLGen_PeerNotifySettings_peerNotifySettings_layer159();
            case TLRPC.TL_peerNotifySettings_layer139.constructor:
                return new TLRPC.TL_peerNotifySettings_layer139();
            case TLRPC.TL_peerNotifySettings_layer77.constructor:
                return new TLRPC.TL_peerNotifySettings_layer77();
            case TLRPC.TL_peerNotifySettings_layer47.constructor:
                return new TLRPC.TL_peerNotifySettings_layer47();
            case TLRPC.TL_peerNotifySettingsEmpty_layer77.constructor:
                return new TLRPC.TL_peerNotifySettingsEmpty_layer77();
        }
        return null;
    }
}
