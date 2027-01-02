// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateMessageExtendedMedia extends TLGen_Update {
    public static final int constructor = 0xd5a41724;

    public TLGen_Peer peer;
    public int msg_id;
    public ArrayList<TLGen_MessageExtendedMedia> extended_media = new ArrayList<>();

    @Override
    public String getName() {
        return "updateMessageExtendedMedia";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_id = stream.readInt32(exception);
        extended_media = Vector.deserialize(stream, TLGen_MessageExtendedMedia::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        Vector.serialize(stream, extended_media);
    }
}
