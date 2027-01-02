// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_exportBotToken extends TLMethod<TLGen_bots_ExportedBotToken> {
    public static final int constructor = 0xbd0d99eb;

    public TLGen_InputUser bot;
    public boolean revoke;

    @Override
    public String getName() {
        return "bots.exportBotToken";
    }

    @Override
    public TLGen_bots_ExportedBotToken deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_bots_ExportedBotToken.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeBool(revoke);
    }
}
