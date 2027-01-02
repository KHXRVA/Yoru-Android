// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_phone_toggleGroupCallRecord extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xf128c708;

    public int flags;
    public boolean start;
    public boolean video;
    public TLGen_InputGroupCall call;
    public String title;
    public boolean video_portrait;

    @Override
    public String getName() {
        return "phone.toggleGroupCallRecord";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, start);
        flags = setFlag(flags, FLAG_1, title != null);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeBool(video_portrait);
        }
    }
}
