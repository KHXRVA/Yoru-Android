// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_ExportedNoPaidMessagesToken extends TLObject {
    public int flags;
    public String token;
    public String url;
    public int expires;

    public static TLGen_ExportedNoPaidMessagesToken TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ExportedNoPaidMessagesToken", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ExportedNoPaidMessagesToken fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ExportedNoPaidMessagesToken_exportedNoPaidMessagesToken.constructor:
                return new TLGen_ExportedNoPaidMessagesToken_exportedNoPaidMessagesToken();
            case TLRPC.TL_exportedNoPaidMessagesToken_layer232.constructor:
                return new TLRPC.TL_exportedNoPaidMessagesToken_layer232();
            case TLRPC.TL_exportedNoPaidMessagesToken_legacy.constructor:
                return new TLRPC.TL_exportedNoPaidMessagesToken_legacy();
        }
        return null;
    }
}
