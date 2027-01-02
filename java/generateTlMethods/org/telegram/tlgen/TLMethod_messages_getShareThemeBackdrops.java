// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getShareThemeBackdrops extends TLMethod<TLGen_ShareThemeBackdrops> {
    public static final int constructor = 0xf4599ef2;

    public int hash;

    @Override
    public String getName() {
        return "messages.getShareThemeBackdrops";
    }

    @Override
    public TLGen_ShareThemeBackdrops deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ShareThemeBackdrops.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
    }
}
