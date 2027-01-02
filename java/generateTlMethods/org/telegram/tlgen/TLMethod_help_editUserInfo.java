// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_help_editUserInfo extends TLMethod<TLGen_help_UserInfo> {
    public static final int constructor = 0x66b91b70;

    public TLGen_InputUser user_id;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();

    @Override
    public String getName() {
        return "help.editUserInfo";
    }

    @Override
    public TLGen_help_UserInfo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_UserInfo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        stream.writeString(message);
        Vector.serialize(stream, entities);
    }
}
