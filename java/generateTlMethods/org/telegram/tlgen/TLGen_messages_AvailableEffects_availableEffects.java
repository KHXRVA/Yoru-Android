// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_messages_AvailableEffects_availableEffects extends TLGen_messages_AvailableEffects {
    public static final int constructor = 0xbddb616e;

    public int hash;

    @Override
    public String getName() {
        return "messages.availableEffects";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt32(exception);
        effects = Vector.deserialize(stream, TLGen_AvailableEffect::TLdeserialize, exception);
        documents = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
        Vector.serialize(stream, effects);
        Vector.serialize(stream, documents);
    }
}
