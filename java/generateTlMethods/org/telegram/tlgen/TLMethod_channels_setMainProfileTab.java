// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_setMainProfileTab extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x3583fcb1;

    public TLGen_InputChannel channel;
    public TLGen_ProfileTab tab;

    @Override
    public String getName() {
        return "channels.setMainProfileTab";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        tab.serializeToStream(stream);
    }
}
