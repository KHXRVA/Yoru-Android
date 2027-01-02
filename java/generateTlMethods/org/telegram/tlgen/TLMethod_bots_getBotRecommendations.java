// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_getBotRecommendations extends TLMethod<TLGen_users_Users> {
    public static final int constructor = 0xa1b70815;

    public TLGen_InputUser bot;

    @Override
    public String getName() {
        return "bots.getBotRecommendations";
    }

    @Override
    public TLGen_users_Users deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_users_Users.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
    }
}
