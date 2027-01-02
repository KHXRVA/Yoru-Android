// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_phone_GroupCallStreamChannels extends TLObject {
    public static final int constructor = 0xd0e482b2;

    public ArrayList<TLGen_GroupCallStreamChannel> channels = new ArrayList<>();

    public static TLGen_phone_GroupCallStreamChannels TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_phone_GroupCallStreamChannels result = TLGen_phone_GroupCallStreamChannels.constructor != constructor ? null : new TLGen_phone_GroupCallStreamChannels();
        return TLdeserialize("phone.groupCallStreamChannels", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "phone.groupCallStreamChannels";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channels = Vector.deserialize(stream, TLGen_GroupCallStreamChannel::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, channels);
    }
}
