// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_channels_getAdminLog extends TLMethod<TLGen_channels_AdminLogResults> {
    public static final int constructor = 0x33ddf480;

    public int flags;
    public TLGen_InputChannel channel;
    public String q;
    public TLGen_ChannelAdminLogEventsFilter events_filter;
    public ArrayList<TLGen_InputUser> admins = new ArrayList<>();
    public long max_id;
    public long min_id;
    public int limit;

    @Override
    public String getName() {
        return "channels.getAdminLog";
    }

    @Override
    public TLGen_channels_AdminLogResults deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_channels_AdminLogResults.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, events_filter != null);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
        stream.writeString(q);
        if (hasFlag(flags, FLAG_0)) {
            events_filter.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, admins);
        }
        stream.writeInt64(max_id);
        stream.writeInt64(min_id);
        stream.writeInt32(limit);
    }
}
