// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_joinGroupCall extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x8fb53057;

    public int flags;
    public boolean muted;
    public boolean video_stopped;
    public TLGen_InputGroupCall call;
    public TLGen_InputPeer join_as;
    public String invite_hash;
    public byte[] public_key;
    public byte[] block;
    public TLGen_DataJSON params;

    @Override
    public String getName() {
        return "phone.joinGroupCall";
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
        flags = setFlag(flags, FLAG_1, invite_hash != null);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
        join_as.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(invite_hash);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeBytes(public_key);
            stream.writeByteArray(block);
        }
        params.serializeToStream(stream);
    }
}
