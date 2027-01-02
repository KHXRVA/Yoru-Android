// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_PrivacyRule_privacyValueDisallowUsers extends TLGen_PrivacyRule {
    public static final int constructor = 0xe4621141;

    public ArrayList<Long> users = new ArrayList<>();

    @Override
    public String getName() {
        return "privacyValueDisallowUsers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        users = Vector.deserializeLong(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeLong(stream, users);
    }
}
