// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_createGroupCall extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x48cdc6d8;

    public int flags;
    public boolean rtmp_stream;
    public TLGen_InputPeer peer;
    public int random_id;
    public String title;
    public int schedule_date;

    @Override
    public String getName() {
        return "phone.createGroupCall";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, rtmp_stream);
        flags = setFlag(flags, FLAG_0, title != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(random_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(schedule_date);
        }
    }
}
