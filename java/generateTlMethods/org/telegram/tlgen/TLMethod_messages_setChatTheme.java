// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_setChatTheme extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x81202c9;

    public TLGen_InputPeer peer;
    public TLGen_InputChatTheme theme;

    @Override
    public String getName() {
        return "messages.setChatTheme";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        theme.serializeToStream(stream);
    }
}
