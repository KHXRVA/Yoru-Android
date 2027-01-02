// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_createBot extends TLMethod<TLGen_User> {
    public static final int constructor = 0xe5b17f2b;

    private int flags;
    public boolean via_deeplink;
    public String name;
    public String username;
    public TLGen_InputUser manager_id;

    @Override
    public String getName() {
        return "bots.createBot";
    }

    @Override
    public TLGen_User deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_User.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, via_deeplink);
        stream.writeInt32(flags);
        stream.writeString(name);
        stream.writeString(username);
        manager_id.serializeToStream(stream);
    }
}
