// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_UrlAuthResult extends TLObject {
    public static TLGen_UrlAuthResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("UrlAuthResult", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_UrlAuthResult fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_UrlAuthResult_urlAuthResultAccepted.constructor:
                return new TLGen_UrlAuthResult_urlAuthResultAccepted();
            case TLGen_UrlAuthResult_urlAuthResultDefault.constructor:
                return new TLGen_UrlAuthResult_urlAuthResultDefault();
            case TLGen_UrlAuthResult_urlAuthResultRequest.constructor:
                return new TLGen_UrlAuthResult_urlAuthResultRequest();
        }
        return null;
    }
}
