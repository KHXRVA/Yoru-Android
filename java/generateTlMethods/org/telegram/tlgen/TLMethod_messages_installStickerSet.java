// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_installStickerSet extends TLMethod<TLGen_messages_StickerSetInstallResult> {
    public static final int constructor = 0xc78fe460;

    public TLGen_InputStickerSet stickerset;
    public boolean archived;

    @Override
    public String getName() {
        return "messages.installStickerSet";
    }

    @Override
    public TLGen_messages_StickerSetInstallResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_StickerSetInstallResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stickerset.serializeToStream(stream);
        stream.writeBool(archived);
    }
}
