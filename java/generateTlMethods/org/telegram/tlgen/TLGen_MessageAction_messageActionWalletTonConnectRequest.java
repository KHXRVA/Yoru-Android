// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionWalletTonConnectRequest extends TLGen_MessageAction {
    public static final int constructor = 0x69b8c4bf;

    public boolean accepted;
    public boolean declined;
    public long session_id;
    public int expires;
    public String topic;
    public String trace_id;
    public String dapp_name;

    @Override
    public String getName() {
        return "messageActionWalletTonConnectRequest";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        accepted = hasFlag(flags, FLAG_2);
        declined = hasFlag(flags, FLAG_3);
        session_id = stream.readInt64(exception);
        expires = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            topic = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            trace_id = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            dapp_name = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, accepted);
        flags = setFlag(flags, FLAG_3, declined);
        flags = setFlag(flags, FLAG_0, topic != null);
        flags = setFlag(flags, FLAG_1, trace_id != null);
        flags = setFlag(flags, FLAG_4, dapp_name != null);
        stream.writeInt32(flags);
        stream.writeInt64(session_id);
        stream.writeInt32(expires);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(topic);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(trace_id);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(dapp_name);
        }
    }
}
