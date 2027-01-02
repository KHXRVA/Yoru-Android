// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_translateText extends TLMethod<TLGen_messages_TranslatedText> {
    public static final int constructor = 0xf635d2ef;

    public int flags;
    public TLGen_InputPeer peer;
    public ArrayList<Integer> id = new ArrayList<>();
    public ArrayList<TLRPC.TL_textWithEntities> text = new ArrayList<>();
    public String to_lang;
    public String tone;
    public String ref;

    @Override
    public String getName() {
        return "messages.translateText";
    }

    @Override
    public TLGen_messages_TranslatedText deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_TranslatedText.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, tone != null);
        flags = setFlag(flags, FLAG_3, ref != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            peer.serializeToStream(stream);
            Vector.serializeInt(stream, id);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, text);
        }
        stream.writeString(to_lang);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(tone);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(ref);
        }
    }
}
