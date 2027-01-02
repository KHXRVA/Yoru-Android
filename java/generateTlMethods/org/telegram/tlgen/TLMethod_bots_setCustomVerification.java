// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_bots_setCustomVerification extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xf4946757;

    private int flags;
    public boolean enabled;
    public TLGen_InputUser bot;
    public TLGen_InputPeer peer;
    public TLRPC.TL_textWithEntities custom_description;

    @Override
    public String getName() {
        return "bots.setCustomVerification";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, enabled);
        flags = setFlag(flags, FLAG_0, bot != null);
        flags = setFlag(flags, FLAG_2, custom_description != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            bot.serializeToStream(stream);
        }
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_2)) {
            custom_description.serializeToStream(stream);
        }
    }
}
