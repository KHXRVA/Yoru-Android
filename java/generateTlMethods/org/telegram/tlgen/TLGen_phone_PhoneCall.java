// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_phone_PhoneCall extends TLObject {
    public static final int constructor = 0xec82e140;

    public TLGen_PhoneCall phone_call;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_phone_PhoneCall TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_phone_PhoneCall result = TLGen_phone_PhoneCall.constructor != constructor ? null : new TLGen_phone_PhoneCall();
        return TLdeserialize("phone.phoneCall", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "phone.phoneCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        phone_call = TLGen_PhoneCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        phone_call.serializeToStream(stream);
        Vector.serialize(stream, users);
    }
}
