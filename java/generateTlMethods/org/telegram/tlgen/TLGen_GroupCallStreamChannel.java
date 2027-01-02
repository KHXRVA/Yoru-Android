// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_GroupCallStreamChannel extends TLObject {
    public static final int constructor = 0x80eb48af;

    public int channel;
    public int scale;
    public long last_timestamp_ms;

    public static TLGen_GroupCallStreamChannel TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_GroupCallStreamChannel result = TLGen_GroupCallStreamChannel.constructor != constructor ? null : new TLGen_GroupCallStreamChannel();
        return TLdeserialize("groupCallStreamChannel", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "groupCallStreamChannel";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel = stream.readInt32(exception);
        scale = stream.readInt32(exception);
        last_timestamp_ms = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(channel);
        stream.writeInt32(scale);
        stream.writeInt64(last_timestamp_ms);
    }
}
