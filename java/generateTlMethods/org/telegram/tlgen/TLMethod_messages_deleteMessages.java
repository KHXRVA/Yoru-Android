// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_deleteMessages extends TLMethod<TLGen_messages_AffectedMessages> {
    public static final int constructor = 0xe58e95d2;

    private int flags;
    public boolean revoke;
    public ArrayList<Integer> id = new ArrayList<>();

    public static TLMethod_messages_deleteMessages TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLMethod_messages_deleteMessages result = TLMethod_messages_deleteMessages.constructor != constructor ? null : new TLMethod_messages_deleteMessages();
        return TLdeserialize("messages.deleteMessages", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.deleteMessages";
    }

    @Override
    public TLGen_messages_AffectedMessages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AffectedMessages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        revoke = hasFlag(flags, FLAG_0);
        id = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, revoke);
        stream.writeInt32(flags);
        Vector.serializeInt(stream, id);
    }
}
