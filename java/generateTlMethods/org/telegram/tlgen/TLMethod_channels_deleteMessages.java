// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_channels_deleteMessages extends TLMethod<TLGen_messages_AffectedMessages> {
    public static final int constructor = 0x84c1fd4e;

    public TLGen_InputChannel channel;
    public ArrayList<Integer> id = new ArrayList<>();

    public static TLMethod_channels_deleteMessages TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLMethod_channels_deleteMessages result = TLMethod_channels_deleteMessages.constructor != constructor ? null : new TLMethod_channels_deleteMessages();
        return TLdeserialize("channels.deleteMessages", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "channels.deleteMessages";
    }

    @Override
    public TLGen_messages_AffectedMessages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AffectedMessages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel = TLGen_InputChannel.TLdeserialize(stream, stream.readInt32(exception), exception);
        id = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        Vector.serializeInt(stream, id);
    }
}
