// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getTermsOfServiceUpdate extends TLMethod<TLGen_help_TermsOfServiceUpdate> {
    public static final int constructor = 0x2ca51fd1;

    @Override
    public String getName() {
        return "help.getTermsOfServiceUpdate";
    }

    @Override
    public TLGen_help_TermsOfServiceUpdate deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_TermsOfServiceUpdate.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
