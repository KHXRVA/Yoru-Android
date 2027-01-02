// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_WebBrowserSettings_webBrowserSettings extends TLGen_account_WebBrowserSettings {
    public static final int constructor = 0x79eb8cb3;

    private int flags;
    public boolean open_external_browser;
    public boolean display_close_button;
    public ArrayList<TLGen_WebDomainException> external_exceptions = new ArrayList<>();
    public ArrayList<TLGen_WebDomainException> inapp_exceptions = new ArrayList<>();
    public long hash;

    @Override
    public String getName() {
        return "account.webBrowserSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        open_external_browser = hasFlag(flags, FLAG_0);
        display_close_button = hasFlag(flags, FLAG_1);
        external_exceptions = Vector.deserialize(stream, TLGen_WebDomainException::TLdeserialize, exception);
        inapp_exceptions = Vector.deserialize(stream, TLGen_WebDomainException::TLdeserialize, exception);
        hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, open_external_browser);
        flags = setFlag(flags, FLAG_1, display_close_button);
        stream.writeInt32(flags);
        Vector.serialize(stream, external_exceptions);
        Vector.serialize(stream, inapp_exceptions);
        stream.writeInt64(hash);
    }
}
