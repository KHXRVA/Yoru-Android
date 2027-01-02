// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

public final class TLMethod_messages_sendPaidReaction extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x58bbcb50;

    private int flags;
    public TLGen_InputPeer peer;
    public int msg_id;
    public int count;
    public long random_id;
    public TL_stars.PaidReactionPrivacy isPrivate;

    @Override
    public String getName() {
        return "messages.sendPaidReaction";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, isPrivate != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        stream.writeInt32(count);
        stream.writeInt64(random_id);
        if (hasFlag(flags, FLAG_0)) {
            isPrivate.serializeToStream(stream);
        }
    }
}
