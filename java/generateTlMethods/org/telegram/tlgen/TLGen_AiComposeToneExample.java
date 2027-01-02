// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_AiComposeToneExample extends TLObject {
    public static final int constructor = 0xf1d628ec;

    public TLRPC.TL_textWithEntities from;
    public TLRPC.TL_textWithEntities to;

    public static TLGen_AiComposeToneExample TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_AiComposeToneExample result = TLGen_AiComposeToneExample.constructor != constructor ? null : new TLGen_AiComposeToneExample();
        return TLdeserialize("aiComposeToneExample", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "aiComposeToneExample";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        from = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        to = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        from.serializeToStream(stream);
        to.serializeToStream(stream);
    }
}
