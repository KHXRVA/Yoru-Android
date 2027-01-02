// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_channels_reportSpam extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xf44a8315;

    public TLGen_InputChannel channel;
    public TLGen_InputPeer participant;
    public ArrayList<Integer> id = new ArrayList<>();

    @Override
    public String getName() {
        return "channels.reportSpam";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        participant.serializeToStream(stream);
        Vector.serializeInt(stream, id);
    }
}
