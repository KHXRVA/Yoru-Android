// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_AttachMenuPeerType implements TLEnum {
    attachMenuPeerTypeBotPM(0xc32bfa1a),
    attachMenuPeerTypeBroadcast(0x7bfbdefc),
    attachMenuPeerTypeChat(0x509113f),
    attachMenuPeerTypePM(0xf146d31f),
    attachMenuPeerTypeSameBotPM(0x7d6be90e);

    private final int constructor;

    TLGen_AttachMenuPeerType(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_AttachMenuPeerType TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_AttachMenuPeerType result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "AttachMenuPeerType", constructor, exception);
        }
        return result;
    }

    private static TLGen_AttachMenuPeerType fromConstructor(int constructor) {
        switch (constructor) {
            case 0xc32bfa1a:
                return attachMenuPeerTypeBotPM;
            case 0x7bfbdefc:
                return attachMenuPeerTypeBroadcast;
            case 0x509113f:
                return attachMenuPeerTypeChat;
            case 0xf146d31f:
                return attachMenuPeerTypePM;
            case 0x7d6be90e:
                return attachMenuPeerTypeSameBotPM;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
