// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_readMessageContents extends TLMethod<TLGen_messages_AffectedMessages> {
    public static final int constructor = 0x36a73f77;

    public ArrayList<Integer> id = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.readMessageContents";
    }

    @Override
    public TLGen_messages_AffectedMessages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AffectedMessages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeInt(stream, id);
    }
}
