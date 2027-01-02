// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_channels_getChannels extends TLMethod<TLGen_messages_Chats> {
    public static final int constructor = 0xa7f6bbb;

    public ArrayList<TLGen_InputChannel> id = new ArrayList<>();

    @Override
    public String getName() {
        return "channels.getChannels";
    }

    @Override
    public TLGen_messages_Chats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Chats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, id);
    }
}
