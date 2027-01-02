// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_account_SentEmailCode extends TLObject {
    public static final int constructor = 0x811f854f;

    public String email_pattern;
    public int length;

    public static TLGen_account_SentEmailCode TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_SentEmailCode result = TLGen_account_SentEmailCode.constructor != constructor ? null : new TLGen_account_SentEmailCode();
        return TLdeserialize("account.sentEmailCode", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.sentEmailCode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        email_pattern = stream.readString(exception);
        length = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(email_pattern);
        stream.writeInt32(length);
    }
}
