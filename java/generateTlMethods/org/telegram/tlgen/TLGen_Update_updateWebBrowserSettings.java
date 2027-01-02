// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateWebBrowserSettings extends TLGen_Update {
    public static final int constructor = 0xc39a2ade;

    private int flags;
    public boolean open_external_browser;
    public boolean display_close_button;

    @Override
    public String getName() {
        return "updateWebBrowserSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        open_external_browser = hasFlag(flags, FLAG_0);
        display_close_button = hasFlag(flags, FLAG_1);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, open_external_browser);
        flags = setFlag(flags, FLAG_1, display_close_button);
        stream.writeInt32(flags);
    }
}
