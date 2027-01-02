// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getWallPaper extends TLMethod<TLGen_WallPaper> {
    public static final int constructor = 0xfc8ddbea;

    public TLGen_InputWallPaper wallpaper;

    @Override
    public String getName() {
        return "account.getWallPaper";
    }

    @Override
    public TLGen_WallPaper deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_WallPaper.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        wallpaper.serializeToStream(stream);
    }
}
