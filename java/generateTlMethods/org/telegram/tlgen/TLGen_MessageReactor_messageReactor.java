// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageReactor_messageReactor extends TLGen_MessageReactor {
    public static final int constructor = 0x4ba3a95a;

    @Override
    public String getName() {
        return "messageReactor";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        top = hasFlag(flags, FLAG_0);
        my = hasFlag(flags, FLAG_1);
        anonymous = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_3)) {
            peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, top);
        flags = setFlag(flags, FLAG_1, my);
        flags = setFlag(flags, FLAG_2, anonymous);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_3)) {
            peer_id.serializeToStream(stream);
        }
        stream.writeInt32(count);
    }
}
