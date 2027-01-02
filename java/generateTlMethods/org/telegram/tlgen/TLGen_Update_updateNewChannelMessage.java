// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Update_updateNewChannelMessage extends TLGen_Update {
    public static final int constructor = 0x62ba04d9;

    public TLRPC.Message message;
    public int pts;
    public int pts_count;

    @Override
    public String getName() {
        return "updateNewChannelMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        message = TLRPC.Message.TLdeserialize(stream, stream.readInt32(exception), exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        message.serializeToStream(stream);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
    }
}
