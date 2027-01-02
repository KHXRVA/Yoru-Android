// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_toggleUsername extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x50f24105;

    public TLGen_InputChannel channel;
    public String username;
    public boolean active;

    @Override
    public String getName() {
        return "channels.toggleUsername";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        stream.writeString(username);
        stream.writeBool(active);
    }
}
