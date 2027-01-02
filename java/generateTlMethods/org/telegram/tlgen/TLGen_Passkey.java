// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_Passkey extends TLObject {
    public static final int constructor = 0x98613ebf;

    private int flags;
    public String id;
    public String name;
    public int date;
    public long software_emoji_id;
    public int last_usage_date;

    public static TLGen_Passkey TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Passkey result = TLGen_Passkey.constructor != constructor ? null : new TLGen_Passkey();
        return TLdeserialize("passkey", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "passkey";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        id = stream.readString(exception);
        name = stream.readString(exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            software_emoji_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            last_usage_date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(id);
        stream.writeString(name);
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(software_emoji_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(last_usage_date);
        }
    }
}
