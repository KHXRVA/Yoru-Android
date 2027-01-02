// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelParticipantsFilter_channelParticipantsContacts extends TLGen_ChannelParticipantsFilter {
    public static final int constructor = 0xbb6ae88d;

    @Override
    public String getName() {
        return "channelParticipantsContacts";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        q = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(q);
    }
}
