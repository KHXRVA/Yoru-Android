// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_BotProfileWidget extends TLObject {
    public static final int constructor = 0x7c1a8022;

    private int flags;
    public boolean can_query;
    public boolean background_query;
    public byte[] payload;
    public String public_data;
    public long public_data_hash;
    public String chat_data;

    public static TLGen_BotProfileWidget TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BotProfileWidget result = TLGen_BotProfileWidget.constructor != constructor ? null : new TLGen_BotProfileWidget();
        return TLdeserialize("botProfileWidget", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "botProfileWidget";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        can_query = hasFlag(flags, FLAG_0);
        background_query = hasFlag(flags, FLAG_1);
        payload = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_2)) {
            public_data = stream.readString(exception);
            public_data_hash = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            chat_data = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, can_query);
        flags = setFlag(flags, FLAG_1, background_query);
        flags = setFlag(flags, FLAG_2, public_data != null);
        flags = setFlag(flags, FLAG_3, chat_data != null);
        stream.writeInt32(flags);
        stream.writeByteArray(payload);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(public_data);
            stream.writeInt64(public_data_hash);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(chat_data);
        }
    }
}
