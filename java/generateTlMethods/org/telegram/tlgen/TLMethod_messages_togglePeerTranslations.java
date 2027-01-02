// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_togglePeerTranslations extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xe47cb579;

    private int flags;
    public boolean disabled;
    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "messages.togglePeerTranslations";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, disabled);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
    }
}
