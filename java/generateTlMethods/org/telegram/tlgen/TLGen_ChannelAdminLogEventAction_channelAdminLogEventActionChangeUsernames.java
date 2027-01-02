// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeUsernames extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xf04fb3a9;

    public ArrayList<String> prev_value = new ArrayList<>();
    public ArrayList<String> new_value = new ArrayList<>();

    @Override
    public String getName() {
        return "channelAdminLogEventActionChangeUsernames";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_value = Vector.deserializeString(stream, exception);
        new_value = Vector.deserializeString(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeString(stream, prev_value);
        Vector.serializeString(stream, new_value);
    }
}
