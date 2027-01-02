// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_TranslatedText extends TLObject {
    public static final int constructor = 0x33db32f8;

    public ArrayList<TLRPC.TL_textWithEntities> result = new ArrayList<>();

    public static TLGen_messages_TranslatedText TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_TranslatedText result = TLGen_messages_TranslatedText.constructor != constructor ? null : new TLGen_messages_TranslatedText();
        return TLdeserialize("messages.translateResult", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.translateResult";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        result = Vector.deserialize(stream, TLRPC.TL_textWithEntities::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, result);
    }
}
