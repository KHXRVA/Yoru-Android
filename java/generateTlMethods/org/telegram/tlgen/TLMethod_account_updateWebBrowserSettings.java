// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_updateWebBrowserSettings extends TLMethod<TLGen_account_WebBrowserSettings> {
    public static final int constructor = 0x9adf82fe;

    private int flags;
    public boolean open_external_browser;
    public boolean display_close_button;

    @Override
    public String getName() {
        return "account.updateWebBrowserSettings";
    }

    @Override
    public TLGen_account_WebBrowserSettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_WebBrowserSettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, open_external_browser);
        flags = setFlag(flags, FLAG_1, display_close_button);
        stream.writeInt32(flags);
    }
}
