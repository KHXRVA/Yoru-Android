// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_toggleSuggestedPostApproval extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x8107455c;

    public int flags;
    public boolean reject;
    public TLGen_InputPeer peer;
    public int msg_id;
    public int schedule_date;
    public String reject_comment;

    @Override
    public String getName() {
        return "messages.toggleSuggestedPostApproval";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, reject);
        flags = setFlag(flags, FLAG_2, reject_comment != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(schedule_date);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(reject_comment);
        }
    }
}
