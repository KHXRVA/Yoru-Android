// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputDocument extends TLObject {
    public long id;
    public long access_hash;
    public byte[] file_reference;

    public static TLGen_InputDocument TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputDocument", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputDocument fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputDocument_inputDocument.constructor:
                return new TLGen_InputDocument_inputDocument();
            case TLGen_InputDocument_inputDocumentEmpty.constructor:
                return new TLGen_InputDocument_inputDocumentEmpty();
        }
        return null;
    }
}
