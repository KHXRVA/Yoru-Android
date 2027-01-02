// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ChatOnlines extends TLObject {
    public static final int constructor = 0xf041e250;

    public int onlines;

    public static TLGen_ChatOnlines TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ChatOnlines result = TLGen_ChatOnlines.constructor != constructor ? null : new TLGen_ChatOnlines();
        return TLdeserialize("chatOnlines", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "chatOnlines";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        onlines = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(onlines);
    }
}
