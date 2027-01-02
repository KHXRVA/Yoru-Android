// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_TranslatedRichMessage extends TLObject {
    public static final int constructor = 0x4203998f;

    public ArrayList<TLGen_RichMessage> result = new ArrayList<>();

    public static TLGen_messages_TranslatedRichMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_TranslatedRichMessage result = TLGen_messages_TranslatedRichMessage.constructor != constructor ? null : new TLGen_messages_TranslatedRichMessage();
        return TLdeserialize("messages.translatedRichMessage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.translatedRichMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        result = Vector.deserialize(stream, TLGen_RichMessage::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, result);
    }
}
