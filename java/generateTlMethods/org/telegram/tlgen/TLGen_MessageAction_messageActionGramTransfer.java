// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionGramTransfer extends TLGen_MessageAction {
    public static final int constructor = 0x34f87469;

    public boolean comment_encrypted;
    public String peer_address;
    public String transaction_id;
    public String comment;
    public String onramp_provider_name;
    public boolean comment_encrypted_preparing;

    @Override
    public String getName() {
        return "messageActionGramTransfer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        comment_encrypted = hasFlag(flags, FLAG_1);
        amount = stream.readInt64(exception);
        peer_address = stream.readString(exception);
        transaction_id = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            comment = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            onramp_provider_name = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, comment_encrypted);
        flags = setFlag(flags, FLAG_0, comment != null);
        flags = setFlag(flags, FLAG_2, onramp_provider_name != null);
        stream.writeInt32(flags);
        stream.writeInt64(amount);
        stream.writeString(peer_address);
        stream.writeString(transaction_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(comment);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(onramp_provider_name);
        }
    }
}
