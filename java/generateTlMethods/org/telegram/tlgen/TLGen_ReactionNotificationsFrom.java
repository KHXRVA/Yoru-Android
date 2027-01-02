// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_ReactionNotificationsFrom implements TLEnum {
    reactionNotificationsFromAll(0x4b9e22a0),
    reactionNotificationsFromContacts(0xbac3a61a);

    private final int constructor;

    TLGen_ReactionNotificationsFrom(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_ReactionNotificationsFrom TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ReactionNotificationsFrom result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "ReactionNotificationsFrom", constructor, exception);
        }
        return result;
    }

    private static TLGen_ReactionNotificationsFrom fromConstructor(int constructor) {
        switch (constructor) {
            case 0x4b9e22a0:
                return reactionNotificationsFromAll;
            case 0xbac3a61a:
                return reactionNotificationsFromContacts;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
