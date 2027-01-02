// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_account_uploadRingtone extends TLMethod<TLRPC.Document> {
    public static final int constructor = 0x831a83a2;

    public TLGen_InputFile file;
    public String file_name;
    public String mime_type;

    @Override
    public String getName() {
        return "account.uploadRingtone";
    }

    @Override
    public TLRPC.Document deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.Document.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        file.serializeToStream(stream);
        stream.writeString(file_name);
        stream.writeString(mime_type);
    }
}
