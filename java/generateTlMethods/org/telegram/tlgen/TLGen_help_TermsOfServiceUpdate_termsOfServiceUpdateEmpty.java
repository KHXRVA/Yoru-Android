// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_help_TermsOfServiceUpdate_termsOfServiceUpdateEmpty extends TLGen_help_TermsOfServiceUpdate {
    public static final int constructor = 0xe3309f7f;

    public int expires;

    @Override
    public String getName() {
        return "help.termsOfServiceUpdateEmpty";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        expires = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(expires);
    }
}
