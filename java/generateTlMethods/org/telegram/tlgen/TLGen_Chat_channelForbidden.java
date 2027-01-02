// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_Chat_channelForbidden extends TLGen_Chat {
    public static final int constructor = 0x17d493d5;

    public int until_date;

    @Override
    public String getName() {
        return "channelForbidden";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        broadcast = hasFlag(flags, FLAG_5);
        megagroup = hasFlag(flags, FLAG_8);
        monoforum = hasFlag(flags, FLAG_10);
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_16)) {
            until_date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_5, broadcast);
        flags = setFlag(flags, FLAG_8, megagroup);
        flags = setFlag(flags, FLAG_10, monoforum);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_16)) {
            stream.writeInt32(until_date);
        }
    }
}
