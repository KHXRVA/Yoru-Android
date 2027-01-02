// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateWebBrowserException extends TLGen_Update {
    public static final int constructor = 0x140502d1;

    public int flags;
    public boolean delete;
    public boolean open_external_browser;
    public TLGen_WebDomainException exception;

    @Override
    public String getName() {
        return "updateWebBrowserException";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        delete = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_0)) {
            open_external_browser = stream.readBool(exception);
        }
        this.exception = TLGen_WebDomainException.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, delete);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeBool(open_external_browser);
        }
        exception.serializeToStream(stream);
    }
}
