// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getWallPapers extends TLMethod<TLGen_account_WallPapers> {
    public static final int constructor = 0x7967d36;

    public long hash;

    @Override
    public String getName() {
        return "account.getWallPapers";
    }

    @Override
    public TLGen_account_WallPapers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_WallPapers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
