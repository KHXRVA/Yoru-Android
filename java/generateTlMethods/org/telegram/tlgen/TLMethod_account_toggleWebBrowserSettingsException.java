// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_toggleWebBrowserSettingsException extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x60ed4229;

    public int flags;
    public boolean delete;
    public boolean open_external_browser;
    public String url;

    @Override
    public String getName() {
        return "account.toggleWebBrowserSettingsException";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, delete);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeBool(open_external_browser);
        }
        stream.writeString(url);
    }
}
