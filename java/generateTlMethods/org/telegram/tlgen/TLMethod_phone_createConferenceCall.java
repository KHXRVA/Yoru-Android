// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_createConferenceCall extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x7d0444bb;

    private int flags;
    public boolean muted;
    public boolean video_stopped;
    public boolean join;
    public int random_id;
    public byte[] public_key;
    public byte[] block;
    public TLGen_DataJSON params;

    @Override
    public String getName() {
        return "phone.createConferenceCall";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, muted);
        flags = setFlag(flags, FLAG_2, video_stopped);
        stream.writeInt32(flags);
        stream.writeInt32(random_id);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeBytes(public_key);
            stream.writeByteArray(block);
            params.serializeToStream(stream);
        }
    }
}
