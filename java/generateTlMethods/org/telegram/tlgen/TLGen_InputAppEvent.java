// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputAppEvent extends TLObject {
    public static final int constructor = 0x1d1b1245;

    public double time;
    public String type;
    public long peer;
    public TLGen_JSONValue data;

    public static TLGen_InputAppEvent TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputAppEvent result = TLGen_InputAppEvent.constructor != constructor ? null : new TLGen_InputAppEvent();
        return TLdeserialize("inputAppEvent", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputAppEvent";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        time = stream.readDouble(exception);
        type = stream.readString(exception);
        peer = stream.readInt64(exception);
        data = TLGen_JSONValue.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeDouble(time);
        stream.writeString(type);
        stream.writeInt64(peer);
        data.serializeToStream(stream);
    }
}
