// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_bots_getPreviewMedias extends TLMethod<Vector<TLGen_BotPreviewMedia>> {
    public static final int constructor = 0xa2a5594d;

    public TLGen_InputUser bot;

    @Override
    public String getName() {
        return "bots.getPreviewMedias";
    }

    @Override
    public Vector<TLGen_BotPreviewMedia> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_BotPreviewMedia::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
    }
}
