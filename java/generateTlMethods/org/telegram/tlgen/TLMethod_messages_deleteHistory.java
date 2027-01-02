// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_deleteHistory extends TLMethod<TLGen_messages_AffectedHistory> {
    public static final int constructor = 0xb08f922a;

    public int flags;
    public boolean just_clear;
    public boolean revoke;
    public TLGen_InputPeer peer;
    public int max_id;
    public int min_date;
    public int max_date;

    @Override
    public String getName() {
        return "messages.deleteHistory";
    }

    @Override
    public TLGen_messages_AffectedHistory deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AffectedHistory.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, just_clear);
        flags = setFlag(flags, FLAG_1, revoke);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(max_id);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(min_date);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(max_date);
        }
    }
}
