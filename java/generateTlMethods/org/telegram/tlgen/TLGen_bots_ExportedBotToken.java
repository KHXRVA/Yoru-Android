// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_bots_ExportedBotToken extends TLObject {
    public static final int constructor = 0x3c60b621;

    public String token;

    public static TLGen_bots_ExportedBotToken TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_bots_ExportedBotToken result = TLGen_bots_ExportedBotToken.constructor != constructor ? null : new TLGen_bots_ExportedBotToken();
        return TLdeserialize("bots.exportedBotToken", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "bots.exportedBotToken";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        token = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(token);
    }
}
