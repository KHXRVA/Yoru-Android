// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getUserInfo extends TLMethod<TLGen_help_UserInfo> {
    public static final int constructor = 0x38a08d3;

    public TLGen_InputUser user_id;

    @Override
    public String getName() {
        return "help.getUserInfo";
    }

    @Override
    public TLGen_help_UserInfo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_UserInfo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
    }
}
