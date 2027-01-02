// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChannelWebPage extends TLGen_Update {
    public static final int constructor = 0x2f2ba99f;

    public long channel_id;
    public TLGen_WebPage webpage;
    public int pts;
    public int pts_count;

    @Override
    public String getName() {
        return "updateChannelWebPage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt64(exception);
        webpage = TLGen_WebPage.TLdeserialize(stream, stream.readInt32(exception), exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(channel_id);
        webpage.serializeToStream(stream);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
    }
}
