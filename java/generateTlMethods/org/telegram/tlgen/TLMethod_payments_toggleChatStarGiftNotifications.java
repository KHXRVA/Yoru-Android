// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_toggleChatStarGiftNotifications extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x60eaefa1;

    private int flags;
    public boolean enabled;
    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "payments.toggleChatStarGiftNotifications";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, enabled);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
    }
}
