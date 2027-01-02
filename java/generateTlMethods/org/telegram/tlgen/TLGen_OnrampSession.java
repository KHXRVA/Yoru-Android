// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_OnrampSession extends TLObject {
    public static final int constructor = 0xd1e42e24;

    public String provider;
    public String session_id;
    public String url;
    public int expires_date;

    public static TLGen_OnrampSession TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_OnrampSession result = TLGen_OnrampSession.constructor != constructor ? null : new TLGen_OnrampSession();
        return TLdeserialize("onrampSession", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "onrampSession";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        provider = stream.readString(exception);
        session_id = stream.readString(exception);
        url = stream.readString(exception);
        expires_date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(provider);
        stream.writeString(session_id);
        stream.writeString(url);
        stream.writeInt32(expires_date);
    }
}
