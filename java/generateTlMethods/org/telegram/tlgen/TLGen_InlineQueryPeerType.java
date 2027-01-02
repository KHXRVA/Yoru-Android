// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_InlineQueryPeerType implements TLEnum {
    inlineQueryPeerTypeBotPM(0xe3b2d0c),
    inlineQueryPeerTypeBroadcast(0x6334ee9a),
    inlineQueryPeerTypeChat(0xd766c50a),
    inlineQueryPeerTypeMegagroup(0x5ec4be43),
    inlineQueryPeerTypePM(0x833c0fac),
    inlineQueryPeerTypeSameBotPM(0x3081ed9d);

    private final int constructor;

    TLGen_InlineQueryPeerType(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_InlineQueryPeerType TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InlineQueryPeerType result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "InlineQueryPeerType", constructor, exception);
        }
        return result;
    }

    private static TLGen_InlineQueryPeerType fromConstructor(int constructor) {
        switch (constructor) {
            case 0xe3b2d0c:
                return inlineQueryPeerTypeBotPM;
            case 0x6334ee9a:
                return inlineQueryPeerTypeBroadcast;
            case 0xd766c50a:
                return inlineQueryPeerTypeChat;
            case 0x5ec4be43:
                return inlineQueryPeerTypeMegagroup;
            case 0x833c0fac:
                return inlineQueryPeerTypePM;
            case 0x3081ed9d:
                return inlineQueryPeerTypeSameBotPM;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
