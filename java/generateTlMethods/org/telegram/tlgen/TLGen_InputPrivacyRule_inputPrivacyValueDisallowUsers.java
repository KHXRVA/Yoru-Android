// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_InputPrivacyRule_inputPrivacyValueDisallowUsers extends TLGen_InputPrivacyRule {
    public static final int constructor = 0x90110467;

    public ArrayList<TLGen_InputUser> users = new ArrayList<>();

    @Override
    public String getName() {
        return "inputPrivacyValueDisallowUsers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        users = Vector.deserialize(stream, TLGen_InputUser::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, users);
    }
}
