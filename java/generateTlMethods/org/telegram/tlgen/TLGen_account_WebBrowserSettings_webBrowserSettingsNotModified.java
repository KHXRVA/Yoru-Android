// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_WebBrowserSettings_webBrowserSettingsNotModified extends TLGen_account_WebBrowserSettings {
    public static final int constructor = 0xc31c8f4e;

    @Override
    public String getName() {
        return "account.webBrowserSettingsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
