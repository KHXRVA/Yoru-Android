// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_setCallRating extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x59ead627;

    private int flags;
    public boolean user_initiative;
    public TLGen_InputPhoneCall peer;
    public int rating;
    public String comment;

    @Override
    public String getName() {
        return "phone.setCallRating";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, user_initiative);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(rating);
        stream.writeString(comment);
    }
}
