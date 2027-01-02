// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_TonConnectRequest extends TLObject {
    public static final int constructor = 0xa15f8513;

    private int flags;
    public long session_id;
    public int msg_id;
    public byte[] body;
    public int expires;
    public String topic;
    public String trace_id;

    public static TLGen_TonConnectRequest TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_TonConnectRequest result = TLGen_TonConnectRequest.constructor != constructor ? null : new TLGen_TonConnectRequest();
        return TLdeserialize("tonConnectRequest", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "tonConnectRequest";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        session_id = stream.readInt64(exception);
        msg_id = stream.readInt32(exception);
        body = stream.readByteArray(exception);
        expires = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            topic = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            trace_id = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, topic != null);
        flags = setFlag(flags, FLAG_1, trace_id != null);
        stream.writeInt32(flags);
        stream.writeInt64(session_id);
        stream.writeInt32(msg_id);
        stream.writeByteArray(body);
        stream.writeInt32(expires);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(topic);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(trace_id);
        }
    }
}
