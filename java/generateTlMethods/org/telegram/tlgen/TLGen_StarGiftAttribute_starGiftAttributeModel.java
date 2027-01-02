// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_StarGiftAttribute_starGiftAttributeModel extends TLGen_StarGiftAttribute {
    public static final int constructor = 0x565251e2;

    int flags;
    public boolean crafted;
    public TLRPC.Document document;

    @Override
    public String getName() {
        return "starGiftAttributeModel";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        crafted = hasFlag(flags, FLAG_0);
        name = stream.readString(exception);
        document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        rarity = TLGen_StarGiftAttributeRarity.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, crafted);
        stream.writeInt32(flags);
        stream.writeString(name);
        document.serializeToStream(stream);
        rarity.serializeToStream(stream);
    }
}
