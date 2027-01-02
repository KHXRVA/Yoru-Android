// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Dialog_dialogCommunity extends TLGen_Dialog {
    public static final int constructor = 0xf78a0973;

    @Override
    public String getName() {
        return "dialogCommunity";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pinned = hasFlag(flags, FLAG_2);
        community_id = stream.readInt64(exception);
        notify_settings = TLGen_PeerNotifySettings.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, pinned);
        stream.writeInt32(flags);
        stream.writeInt64(community_id);
        notify_settings.serializeToStream(stream);
    }
}
