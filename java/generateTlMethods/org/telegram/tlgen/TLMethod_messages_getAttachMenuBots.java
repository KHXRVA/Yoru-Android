// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getAttachMenuBots extends TLMethod<TLGen_AttachMenuBots> {
    public static final int constructor = 0x16fcc2cb;

    public long hash;

    @Override
    public String getName() {
        return "messages.getAttachMenuBots";
    }

    @Override
    public TLGen_AttachMenuBots deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_AttachMenuBots.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
