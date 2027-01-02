// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_TonConnectNextEventId extends TLObject {
    public static final int constructor = 0x582464e3;

    public long event_id;

    public static TLGen_TonConnectNextEventId TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_TonConnectNextEventId result = TLGen_TonConnectNextEventId.constructor != constructor ? null : new TLGen_TonConnectNextEventId();
        return TLdeserialize("tonConnectNextEventId", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "tonConnectNextEventId";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        event_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(event_id);
    }
}
