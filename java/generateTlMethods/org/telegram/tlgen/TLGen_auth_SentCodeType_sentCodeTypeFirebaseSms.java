// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_SentCodeType_sentCodeTypeFirebaseSms extends TLGen_auth_SentCodeType {
    public static final int constructor = 0x9fd736;

    private int flags;
    public long play_integrity_project_id;
    public byte[] play_integrity_nonce;
    public String receipt;
    public int push_timeout;

    @Override
    public String getName() {
        return "auth.sentCodeTypeFirebaseSms";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            nonce = stream.readByteArray(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            play_integrity_project_id = stream.readInt64(exception);
            play_integrity_nonce = stream.readByteArray(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            receipt = stream.readString(exception);
            push_timeout = stream.readInt32(exception);
        }
        length = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeByteArray(nonce);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt64(play_integrity_project_id);
            stream.writeByteArray(play_integrity_nonce);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(receipt);
            stream.writeInt32(push_timeout);
        }
        stream.writeInt32(length);
    }
}
