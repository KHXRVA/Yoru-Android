// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_BotVerification_botVerification extends TLGen_BotVerification {
    public static final int constructor = 0xf72e0ed9;

    @Override
    public String getName() {
        return "botVerification";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        bot_id = stream.readInt64(exception);
        icon = stream.readInt64(exception);
        description = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(bot_id);
        stream.writeInt64(icon);
        description.serializeToStream(stream);
    }
}
