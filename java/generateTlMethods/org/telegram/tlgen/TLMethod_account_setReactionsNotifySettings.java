// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_setReactionsNotifySettings extends TLMethod<TLGen_ReactionsNotifySettings> {
    public static final int constructor = 0x316ce548;

    public TLGen_ReactionsNotifySettings settings;

    @Override
    public String getName() {
        return "account.setReactionsNotifySettings";
    }

    @Override
    public TLGen_ReactionsNotifySettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ReactionsNotifySettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        settings.serializeToStream(stream);
    }
}
