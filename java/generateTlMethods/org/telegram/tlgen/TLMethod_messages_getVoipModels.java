// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_messages_getVoipModels extends TLMethod<Vector<TLGen_VoipModel>> {
    public static final int constructor = 0x208de40b;

    public int version;

    @Override
    public String getName() {
        return "messages.getVoipModels";
    }

    @Override
    public Vector<TLGen_VoipModel> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_VoipModel::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(version);
    }
}
