// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateWebPage extends TLGen_Update {
    public static final int constructor = 0x7f891213;

    public TLGen_WebPage webpage;
    public int pts;
    public int pts_count;

    @Override
    public String getName() {
        return "updateWebPage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        webpage = TLGen_WebPage.TLdeserialize(stream, stream.readInt32(exception), exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        webpage.serializeToStream(stream);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
    }
}
