// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_toggleGroupCallSettings extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x974392f2;

    private int flags;
    public boolean reset_invite_hash;
    public TLGen_InputGroupCall call;
    public Boolean join_muted;
    public Boolean messages_enabled;
    public Long send_paid_messages_stars;

    @Override
    public String getName() {
        return "phone.toggleGroupCallSettings";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, reset_invite_hash);
        flags = setFlag(flags, FLAG_0, join_muted != null);
        flags = setFlag(flags, FLAG_2, messages_enabled != null);
        flags = setFlag(flags, FLAG_3, send_paid_messages_stars != null);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeBool(join_muted);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeBool(messages_enabled);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt64(send_paid_messages_stars);
        }
    }
}
