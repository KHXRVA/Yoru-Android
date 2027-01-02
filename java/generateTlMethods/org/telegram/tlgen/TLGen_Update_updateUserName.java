// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateUserName extends TLGen_Update {
    public static final int constructor = 0xa7848924;

    public long user_id;
    public String first_name;
    public String last_name;
    public ArrayList<TLGen_Username> usernames = new ArrayList<>();

    @Override
    public String getName() {
        return "updateUserName";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        first_name = stream.readString(exception);
        last_name = stream.readString(exception);
        usernames = Vector.deserialize(stream, TLGen_Username::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeString(first_name);
        stream.writeString(last_name);
        Vector.serialize(stream, usernames);
    }
}
