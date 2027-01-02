// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_Timezone extends TLObject {
    public static final int constructor = 0xff9289f5;

    public String id;
    public String name;
    public int utc_offset;

    public static TLGen_Timezone TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Timezone result = TLGen_Timezone.constructor != constructor ? null : new TLGen_Timezone();
        return TLdeserialize("timezone", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "timezone";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readString(exception);
        name = stream.readString(exception);
        utc_offset = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(id);
        stream.writeString(name);
        stream.writeInt32(utc_offset);
    }
}
