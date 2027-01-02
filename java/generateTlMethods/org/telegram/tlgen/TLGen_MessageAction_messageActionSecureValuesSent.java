// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_MessageAction_messageActionSecureValuesSent extends TLGen_MessageAction {
    public static final int constructor = 0xd95c6154;

    public ArrayList<TLGen_SecureValueType> types = new ArrayList<>();

    @Override
    public String getName() {
        return "messageActionSecureValuesSent";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        types = Vector.deserializeEnum(stream, TLGen_SecureValueType::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeEnum(stream, types);
    }
}
