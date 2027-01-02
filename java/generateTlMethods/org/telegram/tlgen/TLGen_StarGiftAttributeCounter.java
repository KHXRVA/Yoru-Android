// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StarGiftAttributeCounter extends TLObject {
    public static final int constructor = 0x2eb1b658;

    public TLGen_StarGiftAttributeId attribute;
    public int count;

    public static TLGen_StarGiftAttributeCounter TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarGiftAttributeCounter result = TLGen_StarGiftAttributeCounter.constructor != constructor ? null : new TLGen_StarGiftAttributeCounter();
        return TLdeserialize("starGiftAttributeCounter", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starGiftAttributeCounter";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        attribute = TLGen_StarGiftAttributeId.TLdeserialize(stream, stream.readInt32(exception), exception);
        count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        attribute.serializeToStream(stream);
        stream.writeInt32(count);
    }
}
