// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updatePrivacy extends TLGen_Update {
    public static final int constructor = 0xee3b272a;

    public TLGen_PrivacyKey key;
    public ArrayList<TLGen_PrivacyRule> rules = new ArrayList<>();

    @Override
    public String getName() {
        return "updatePrivacy";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        key = TLGen_PrivacyKey.TLdeserialize(stream, stream.readInt32(exception), exception);
        rules = Vector.deserialize(stream, TLGen_PrivacyRule::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        key.serializeToStream(stream);
        Vector.serialize(stream, rules);
    }
}
