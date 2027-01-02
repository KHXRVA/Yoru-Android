// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_messages_editFactCheck extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x589ee75;

    public TLGen_InputPeer peer;
    public int msg_id;
    public TLRPC.TL_textWithEntities text;

    @Override
    public String getName() {
        return "messages.editFactCheck";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        text.serializeToStream(stream);
    }
}
