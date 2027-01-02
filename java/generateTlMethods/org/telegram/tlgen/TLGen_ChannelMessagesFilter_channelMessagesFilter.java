// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_ChannelMessagesFilter_channelMessagesFilter extends TLGen_ChannelMessagesFilter {
    public static final int constructor = 0xcd77d957;

    private int flags;
    public boolean exclude_new_messages;
    public ArrayList<TLGen_MessageRange> ranges = new ArrayList<>();

    @Override
    public String getName() {
        return "channelMessagesFilter";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        exclude_new_messages = hasFlag(flags, FLAG_1);
        ranges = Vector.deserialize(stream, TLGen_MessageRange::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, exclude_new_messages);
        stream.writeInt32(flags);
        Vector.serialize(stream, ranges);
    }
}
