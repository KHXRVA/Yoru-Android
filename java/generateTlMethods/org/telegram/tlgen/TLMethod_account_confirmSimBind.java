// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_confirmSimBind extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x5a552844;

    private int flags;
    public String phone_code_hash;
    public String phone_code;
    public TLGen_InputSimInfo sim;
    public TLGen_InputSimStatus status;

    @Override
    public String getName() {
        return "account.confirmSimBind";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, sim != null);
        flags = setFlag(flags, FLAG_1, status != null);
        stream.writeInt32(flags);
        stream.writeString(phone_code_hash);
        stream.writeString(phone_code);
        if (hasFlag(flags, FLAG_0)) {
            sim.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            status.serializeToStream(stream);
        }
    }
}
