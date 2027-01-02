// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_aicompose_saveTone extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x1782cbb1;

    public TLGen_InputAiComposeTone tone;
    public boolean unsave;

    @Override
    public String getName() {
        return "aicompose.saveTone";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        tone.serializeToStream(stream);
        stream.writeBool(unsave);
    }
}
