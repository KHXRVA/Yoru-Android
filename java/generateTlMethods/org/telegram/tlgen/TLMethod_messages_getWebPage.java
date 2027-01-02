// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getWebPage extends TLMethod<TLGen_messages_WebPage> {
    public static final int constructor = 0x8d9692a3;

    public String url;
    public int hash;

    @Override
    public String getName() {
        return "messages.getWebPage";
    }

    @Override
    public TLGen_messages_WebPage deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_WebPage.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeInt32(hash);
    }
}
