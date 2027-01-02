// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_account_uploadTheme extends TLMethod<TLRPC.Document> {
    public static final int constructor = 0x1c3db333;

    private int flags;
    public TLGen_InputFile file;
    public TLGen_InputFile thumb;
    public String file_name;
    public String mime_type;

    @Override
    public String getName() {
        return "account.uploadTheme";
    }

    @Override
    public TLRPC.Document deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.Document.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, thumb != null);
        stream.writeInt32(flags);
        file.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            thumb.serializeToStream(stream);
        }
        stream.writeString(file_name);
        stream.writeString(mime_type);
    }
}
