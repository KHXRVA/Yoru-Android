// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_MyBoost extends TLObject {
    public static final int constructor = 0xc448415c;

    private int flags;
    public int slot;
    public TLGen_Peer peer;
    public int date;
    public int expires;
    public int cooldown_until_date;

    public static TLGen_MyBoost TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_MyBoost result = TLGen_MyBoost.constructor != constructor ? null : new TLGen_MyBoost();
        return TLdeserialize("myBoost", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "myBoost";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        slot = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        date = stream.readInt32(exception);
        expires = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            cooldown_until_date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(slot);
        if (hasFlag(flags, FLAG_0)) {
            peer.serializeToStream(stream);
        }
        stream.writeInt32(date);
        stream.writeInt32(expires);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(cooldown_until_date);
        }
    }
}
