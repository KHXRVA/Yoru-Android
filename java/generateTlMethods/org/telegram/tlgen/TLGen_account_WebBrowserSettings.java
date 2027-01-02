// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_account_WebBrowserSettings extends TLObject {
    public static TLGen_account_WebBrowserSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("account.WebBrowserSettings", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_account_WebBrowserSettings fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_account_WebBrowserSettings_webBrowserSettings.constructor:
                return new TLGen_account_WebBrowserSettings_webBrowserSettings();
            case TLGen_account_WebBrowserSettings_webBrowserSettingsNotModified.constructor:
                return new TLGen_account_WebBrowserSettings_webBrowserSettingsNotModified();
        }
        return null;
    }
}
