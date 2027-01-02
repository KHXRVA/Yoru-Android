// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_SecureRequiredType_secureRequiredTypeOneOf extends TLGen_SecureRequiredType {
    public static final int constructor = 0x27477b4;

    public ArrayList<TLGen_SecureRequiredType> types = new ArrayList<>();

    @Override
    public String getName() {
        return "secureRequiredTypeOneOf";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        types = Vector.deserialize(stream, TLGen_SecureRequiredType::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, types);
    }
}
