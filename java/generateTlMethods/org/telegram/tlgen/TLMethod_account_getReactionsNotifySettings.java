// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getReactionsNotifySettings extends TLMethod<TLGen_ReactionsNotifySettings> {
    public static final int constructor = 0x6dd654c;

    @Override
    public String getName() {
        return "account.getReactionsNotifySettings";
    }

    @Override
    public TLGen_ReactionsNotifySettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ReactionsNotifySettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
