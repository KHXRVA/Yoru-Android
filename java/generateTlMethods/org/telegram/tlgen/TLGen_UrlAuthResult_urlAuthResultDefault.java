// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_UrlAuthResult_urlAuthResultDefault extends TLGen_UrlAuthResult {
    public static final int constructor = 0xa9d6db1f;

    @Override
    public String getName() {
        return "urlAuthResultDefault";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
