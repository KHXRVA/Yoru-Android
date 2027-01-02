// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_messages_summarizeText extends TLMethod<TLRPC.TL_textWithEntities> {
    public static final int constructor = 0xabbbd346;

    private int flags;
    public TLGen_InputPeer peer;
    public int id;
    public String to_lang;
    public String tone;

    @Override
    public String getName() {
        return "messages.summarizeText";
    }

    @Override
    public TLRPC.TL_textWithEntities deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_textWithEntities.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, to_lang != null);
        flags = setFlag(flags, FLAG_2, tone != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(to_lang);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(tone);
        }
    }
}
