// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_saveWallPaper extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x6c5a5b37;

    public TLGen_InputWallPaper wallpaper;
    public boolean unsave;
    public TLGen_WallPaperSettings settings;

    @Override
    public String getName() {
        return "account.saveWallPaper";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        wallpaper.serializeToStream(stream);
        stream.writeBool(unsave);
        settings.serializeToStream(stream);
    }
}
