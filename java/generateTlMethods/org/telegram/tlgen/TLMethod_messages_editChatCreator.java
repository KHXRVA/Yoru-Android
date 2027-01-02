// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_editChatCreator extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xf743b857;

    public TLGen_InputPeer peer;
    public TLGen_InputUser user_id;
    public TLGen_InputCheckPasswordSRP password;

    @Override
    public String getName() {
        return "messages.editChatCreator";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        user_id.serializeToStream(stream);
        password.serializeToStream(stream);
    }
}
