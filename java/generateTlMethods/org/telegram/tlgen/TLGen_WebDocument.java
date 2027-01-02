// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_WebDocument extends TLObject {
    public String url;
    public int size;
    public String mime_type;
    public ArrayList<TLRPC.DocumentAttribute> attributes = new ArrayList<>();
    public long access_hash;

    public static TLGen_WebDocument TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("WebDocument", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_WebDocument fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_WebDocument_webDocument.constructor:
                return new TLGen_WebDocument_webDocument();
            case TLRPC.TL_webDocument_layer81.constructor:
                return new TLRPC.TL_webDocument_layer81();
            case TLGen_WebDocument_webDocumentNoProxy.constructor:
                return new TLGen_WebDocument_webDocumentNoProxy();
        }
        return null;
    }
}
