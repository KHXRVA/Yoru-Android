// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_DialogFilter_dialogFilterChatlist extends TLGen_DialogFilter {
    public static final int constructor = 0x96537bd7;

    @Override
    public String getName() {
        return "dialogFilterChatlist";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        has_my_invites = hasFlag(flags, FLAG_26);
        title_noanimate = hasFlag(flags, FLAG_28);
        id = stream.readInt32(exception);
        title = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_25)) {
            emoticon = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_27)) {
            color = stream.readInt32(exception);
        }
        pinned_peers = Vector.deserialize(stream, TLGen_InputPeer::TLdeserialize, exception);
        include_peers = Vector.deserialize(stream, TLGen_InputPeer::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_26, has_my_invites);
        flags = setFlag(flags, FLAG_28, title_noanimate);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        title.serializeToStream(stream);
        if (hasFlag(flags, FLAG_25)) {
            stream.writeString(emoticon);
        }
        if (hasFlag(flags, FLAG_27)) {
            stream.writeInt32(color);
        }
        Vector.serialize(stream, pinned_peers);
        Vector.serialize(stream, include_peers);
    }
}
