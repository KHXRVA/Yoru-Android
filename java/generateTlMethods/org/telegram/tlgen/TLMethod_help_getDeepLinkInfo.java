// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getDeepLinkInfo extends TLMethod<TLGen_help_DeepLinkInfo> {
    public static final int constructor = 0x3fedc75f;

    public String path;

    @Override
    public String getName() {
        return "help.getDeepLinkInfo";
    }

    @Override
    public TLGen_help_DeepLinkInfo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_DeepLinkInfo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(path);
    }
}
