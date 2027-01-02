// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getInlineBotResults extends TLMethod<TLGen_messages_BotResults> {
    public static final int constructor = 0x514e999d;

    private int flags;
    public TLGen_InputUser bot;
    public TLGen_InputPeer peer;
    public TLGen_InputGeoPoint geo_point;
    public String query;
    public String offset;

    @Override
    public String getName() {
        return "messages.getInlineBotResults";
    }

    @Override
    public TLGen_messages_BotResults deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_BotResults.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, geo_point != null);
        stream.writeInt32(flags);
        bot.serializeToStream(stream);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            geo_point.serializeToStream(stream);
        }
        stream.writeString(query);
        stream.writeString(offset);
    }
}
