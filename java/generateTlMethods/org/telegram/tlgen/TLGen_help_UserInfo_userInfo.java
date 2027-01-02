// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_help_UserInfo_userInfo extends TLGen_help_UserInfo {
    public static final int constructor = 0x1eb3758;

    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public String author;
    public int date;

    @Override
    public String getName() {
        return "help.userInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        message = stream.readString(exception);
        entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        author = stream.readString(exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(message);
        Vector.serialize(stream, entities);
        stream.writeString(author);
        stream.writeInt32(date);
    }
}
