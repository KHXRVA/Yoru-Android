// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_VoipModel extends TLObject {
    public static final int constructor = 0x1736aece;

    public TLRPC.Document document;
    public int version;

    public static TLGen_VoipModel TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_VoipModel result = TLGen_VoipModel.constructor != constructor ? null : new TLGen_VoipModel();
        return TLdeserialize("voipModel", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "voipModel";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        version = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        document.serializeToStream(stream);
        stream.writeInt32(version);
    }
}
