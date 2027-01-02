// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_DialogFilter_dialogFilter extends TLGen_DialogFilter {
    public static final int constructor = 0xaa472651;

    @Override
    public String getName() {
        return "dialogFilter";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        contacts = hasFlag(flags, FLAG_0);
        non_contacts = hasFlag(flags, FLAG_1);
        groups = hasFlag(flags, FLAG_2);
        broadcasts = hasFlag(flags, FLAG_3);
        bots = hasFlag(flags, FLAG_4);
        exclude_muted = hasFlag(flags, FLAG_11);
        exclude_read = hasFlag(flags, FLAG_12);
        exclude_archived = hasFlag(flags, FLAG_13);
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
        exclude_peers = Vector.deserialize(stream, TLGen_InputPeer::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, contacts);
        flags = setFlag(flags, FLAG_1, non_contacts);
        flags = setFlag(flags, FLAG_2, groups);
        flags = setFlag(flags, FLAG_3, broadcasts);
        flags = setFlag(flags, FLAG_4, bots);
        flags = setFlag(flags, FLAG_11, exclude_muted);
        flags = setFlag(flags, FLAG_12, exclude_read);
        flags = setFlag(flags, FLAG_13, exclude_archived);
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
        Vector.serialize(stream, exclude_peers);
    }
}
