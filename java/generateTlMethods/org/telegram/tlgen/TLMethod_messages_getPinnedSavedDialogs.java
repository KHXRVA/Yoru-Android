// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getPinnedSavedDialogs extends TLMethod<TLGen_messages_SavedDialogs> {
    public static final int constructor = 0xd63d94e0;

    @Override
    public String getName() {
        return "messages.getPinnedSavedDialogs";
    }

    @Override
    public TLGen_messages_SavedDialogs deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_SavedDialogs.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
