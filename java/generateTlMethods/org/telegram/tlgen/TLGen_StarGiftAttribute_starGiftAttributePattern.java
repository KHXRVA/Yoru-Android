// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_StarGiftAttribute_starGiftAttributePattern extends TLGen_StarGiftAttribute {
    public static final int constructor = 0x4e7085ea;

    public TLRPC.Document document;

    @Override
    public String getName() {
        return "starGiftAttributePattern";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        name = stream.readString(exception);
        document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        rarity = TLGen_StarGiftAttributeRarity.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(name);
        document.serializeToStream(stream);
        rarity.serializeToStream(stream);
    }
}
