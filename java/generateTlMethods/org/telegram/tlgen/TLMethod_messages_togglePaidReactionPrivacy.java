// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

public final class TLMethod_messages_togglePaidReactionPrivacy extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x435885b5;

    public TLGen_InputPeer peer;
    public int msg_id;
    public TL_stars.PaidReactionPrivacy isPrivate;

    @Override
    public String getName() {
        return "messages.togglePaidReactionPrivacy";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        isPrivate.serializeToStream(stream);
    }
}
