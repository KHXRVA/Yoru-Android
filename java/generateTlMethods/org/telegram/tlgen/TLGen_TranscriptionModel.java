// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_TranscriptionModel extends TLObject {
    public static final int constructor = 0xc16f15;

    public TLRPC.Document document;
    public ArrayList<String> languages = new ArrayList<>();
    public int version;

    public static TLGen_TranscriptionModel TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_TranscriptionModel result = TLGen_TranscriptionModel.constructor != constructor ? null : new TLGen_TranscriptionModel();
        return TLdeserialize("transcriptionModel", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "transcriptionModel";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        languages = Vector.deserializeString(stream, exception);
        version = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        document.serializeToStream(stream);
        Vector.serializeString(stream, languages);
        stream.writeInt32(version);
    }
}
