// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_phone_deleteConferenceCallParticipants extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x8ca60525;

    private int flags;
    public boolean only_left;
    public boolean kick;
    public TLGen_InputGroupCall call;
    public ArrayList<Long> ids = new ArrayList<>();
    public byte[] block;

    @Override
    public String getName() {
        return "phone.deleteConferenceCallParticipants";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, only_left);
        flags = setFlag(flags, FLAG_1, kick);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
        Vector.serializeLong(stream, ids);
        stream.writeByteArray(block);
    }
}
