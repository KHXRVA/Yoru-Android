// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_channels_getMessages extends TLMethod<TLGen_messages_Messages> {
    public static final int constructor = 0xad8c9a23;

    public TLGen_InputChannel channel;
    public ArrayList<TLGen_InputMessage> id = new ArrayList<>();

    @Override
    public String getName() {
        return "channels.getMessages";
    }

    @Override
    public TLGen_messages_Messages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Messages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        Vector.serialize(stream, id);
    }
}
