// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_users_getUsers extends TLMethod<Vector<TLGen_User>> {
    public static final int constructor = 0xd91a548;

    public ArrayList<TLGen_InputUser> id = new ArrayList<>();

    @Override
    public String getName() {
        return "users.getUsers";
    }

    @Override
    public Vector<TLGen_User> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_User::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, id);
    }
}
