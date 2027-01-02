// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_uploadWallPaper extends TLMethod<TLGen_WallPaper> {
    public static final int constructor = 0xe39a8f03;

    private int flags;
    public boolean for_chat;
    public TLGen_InputFile file;
    public String mime_type;
    public TLGen_WallPaperSettings settings;

    @Override
    public String getName() {
        return "account.uploadWallPaper";
    }

    @Override
    public TLGen_WallPaper deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_WallPaper.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, for_chat);
        stream.writeInt32(flags);
        file.serializeToStream(stream);
        stream.writeString(mime_type);
        settings.serializeToStream(stream);
    }
}
