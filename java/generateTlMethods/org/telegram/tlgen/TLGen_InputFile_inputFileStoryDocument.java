// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputFile_inputFileStoryDocument extends TLGen_InputFile {
    public static final int constructor = 0x62dc8b48;

    public TLGen_InputDocument doc;

    @Override
    public String getName() {
        return "inputFileStoryDocument";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        doc = TLGen_InputDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        doc.serializeToStream(stream);
    }
}
