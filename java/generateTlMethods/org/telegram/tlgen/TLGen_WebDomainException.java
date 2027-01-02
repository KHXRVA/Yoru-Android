// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_WebDomainException extends TLObject {
    public static final int constructor = 0x933ca597;

    private int flags;
    public String domain;
    public String url;
    public String title;
    public long favicon;

    public static TLGen_WebDomainException TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_WebDomainException result = TLGen_WebDomainException.constructor != constructor ? null : new TLGen_WebDomainException();
        return TLdeserialize("webDomainException", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "webDomainException";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        domain = stream.readString(exception);
        url = stream.readString(exception);
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            favicon = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(domain);
        stream.writeString(url);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(favicon);
        }
    }
}
