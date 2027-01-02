// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

public abstract class TLGen_BotVerification extends TLObject {
    public long bot_id;
    public long icon;
    public TLRPC.TL_textWithEntities description;

    public static TLGen_BotVerification TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("BotVerification", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_BotVerification fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_BotVerification_botVerification.constructor:
                return new TLGen_BotVerification_botVerification();
            case TL_bots.botVerification_layer229.constructor:
                return new TL_bots.botVerification_layer229();
        }
        return null;
    }
}
