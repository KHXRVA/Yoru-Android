// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_getProfileWidgetPublicData extends TLMethod<TLGen_messages_WidgetPublicData> {
    public static final int constructor = 0x72a0d773;

    public TLGen_InputUser bot;
    public long hash;

    @Override
    public String getName() {
        return "bots.getProfileWidgetPublicData";
    }

    @Override
    public TLGen_messages_WidgetPublicData deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_WidgetPublicData.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeInt64(hash);
    }
}
