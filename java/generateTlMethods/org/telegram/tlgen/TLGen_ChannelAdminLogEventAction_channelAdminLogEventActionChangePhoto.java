// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangePhoto extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x434bd2af;

    public TLRPC.Photo prev_photo;
    public TLRPC.Photo new_photo;

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangePhoto";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_photo.serializeToStream(stream);
        new_photo.serializeToStream(stream);
    }
}
