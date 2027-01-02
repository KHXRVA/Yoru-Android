// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_TopPeerCategory implements TLEnum {
    topPeerCategoryBotsApp(0xfd9e7bec),
    topPeerCategoryBotsGuestChat(0x6c24f3dd),
    topPeerCategoryBotsInline(0x148677e2),
    topPeerCategoryBotsPM(0xab661b5b),
    topPeerCategoryChannels(0x161d9628),
    topPeerCategoryCorrespondents(0x637b7ed),
    topPeerCategoryForwardChats(0xfbeec0f0),
    topPeerCategoryForwardUsers(0xa8406ca9),
    topPeerCategoryGroups(0xbd17a14a),
    topPeerCategoryPhoneCalls(0x1e76a78c);

    private final int constructor;

    TLGen_TopPeerCategory(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_TopPeerCategory TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_TopPeerCategory result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "TopPeerCategory", constructor, exception);
        }
        return result;
    }

    private static TLGen_TopPeerCategory fromConstructor(int constructor) {
        switch (constructor) {
            case 0xfd9e7bec:
                return topPeerCategoryBotsApp;
            case 0x6c24f3dd:
                return topPeerCategoryBotsGuestChat;
            case 0x148677e2:
                return topPeerCategoryBotsInline;
            case 0xab661b5b:
                return topPeerCategoryBotsPM;
            case 0x161d9628:
                return topPeerCategoryChannels;
            case 0x637b7ed:
                return topPeerCategoryCorrespondents;
            case 0xfbeec0f0:
                return topPeerCategoryForwardChats;
            case 0xa8406ca9:
                return topPeerCategoryForwardUsers;
            case 0xbd17a14a:
                return topPeerCategoryGroups;
            case 0x1e76a78c:
                return topPeerCategoryPhoneCalls;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
