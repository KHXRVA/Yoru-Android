// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_account_SimBindState extends TLObject {
    public static final int constructor = 0x61636c5;

    public int flags;
    public boolean bound;
    public boolean primary;
    public boolean weak;
    public boolean required;
    public boolean restricted;
    public boolean limited;
    public int until_date;
    public TLGen_SimBindPrompt prompt;
    public int next_check;
    public long last_seq;

    public static TLGen_account_SimBindState TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_SimBindState result = TLGen_account_SimBindState.constructor != constructor ? null : new TLGen_account_SimBindState();
        return TLdeserialize("account.simBindState", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.simBindState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        bound = hasFlag(flags, FLAG_0);
        primary = hasFlag(flags, FLAG_1);
        weak = hasFlag(flags, FLAG_2);
        required = hasFlag(flags, FLAG_4);
        restricted = hasFlag(flags, FLAG_5);
        limited = hasFlag(flags, FLAG_6);
        if (hasFlag(flags, FLAG_3)) {
            until_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            prompt = TLGen_SimBindPrompt.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            next_check = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            last_seq = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, bound);
        flags = setFlag(flags, FLAG_1, primary);
        flags = setFlag(flags, FLAG_2, weak);
        flags = setFlag(flags, FLAG_4, required);
        flags = setFlag(flags, FLAG_5, restricted);
        flags = setFlag(flags, FLAG_6, limited);
        flags = setFlag(flags, FLAG_7, prompt != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(until_date);
        }
        if (hasFlag(flags, FLAG_7)) {
            prompt.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_8)) {
            stream.writeInt32(next_check);
        }
        if (hasFlag(flags, FLAG_9)) {
            stream.writeInt64(last_seq);
        }
    }
}
