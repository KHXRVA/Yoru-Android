// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputDocument_inputDocumentEmpty extends TLGen_InputDocument {
    public static final int constructor = 0x72f0eaae;

    @Override
    public String getName() {
        return "inputDocumentEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
