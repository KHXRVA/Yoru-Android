// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_deleteWebBrowserSettingsExceptions extends TLMethod<TLGen_account_WebBrowserSettings> {
    public static final int constructor = 0x86a0765d;

    @Override
    public String getName() {
        return "account.deleteWebBrowserSettingsExceptions";
    }

    @Override
    public TLGen_account_WebBrowserSettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_WebBrowserSettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
