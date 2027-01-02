// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_RecentMeUrl extends TLObject {
    public long chat_id;
    public String url;
    public TLGen_ChatInvite chat_invite;
    public long user_id;
    public TLGen_StickerSetCovered set;

    public static TLGen_RecentMeUrl TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("RecentMeUrl", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_RecentMeUrl fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_RecentMeUrl_recentMeUrlChat.constructor:
                return new TLGen_RecentMeUrl_recentMeUrlChat();
            case TLGen_RecentMeUrl_recentMeUrlChatInvite.constructor:
                return new TLGen_RecentMeUrl_recentMeUrlChatInvite();
            case TLGen_RecentMeUrl_recentMeUrlStickerSet.constructor:
                return new TLGen_RecentMeUrl_recentMeUrlStickerSet();
            case TLGen_RecentMeUrl_recentMeUrlUnknown.constructor:
                return new TLGen_RecentMeUrl_recentMeUrlUnknown();
            case TLGen_RecentMeUrl_recentMeUrlUser.constructor:
                return new TLGen_RecentMeUrl_recentMeUrlUser();
        }
        return null;
    }
}
