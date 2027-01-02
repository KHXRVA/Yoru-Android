// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_FactCheck extends TLObject {
    public static final int constructor = 0xb89bfccf;

    private int flags;
    public boolean need_check;
    public String country;
    public TLRPC.TL_textWithEntities text;
    public long hash;

    public static TLGen_FactCheck TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_FactCheck result = TLGen_FactCheck.constructor != constructor ? null : new TLGen_FactCheck();
        return TLdeserialize("factCheck", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "factCheck";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        need_check = hasFlag(flags, FLAG_0);
        if (hasFlag(flags, FLAG_1)) {
            country = stream.readString(exception);
            text = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, need_check);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(country);
            text.serializeToStream(stream);
        }
        stream.writeInt64(hash);
    }
}
