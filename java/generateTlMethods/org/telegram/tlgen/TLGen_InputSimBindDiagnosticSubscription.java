// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputSimBindDiagnosticSubscription extends TLObject {
    public static final int constructor = 0x24ece61c;

    public int flags;
    public int subscription_id;
    public int slot_index;
    public int sim_state;
    public String home_mcc_mnc;

    public static TLGen_InputSimBindDiagnosticSubscription TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputSimBindDiagnosticSubscription result = TLGen_InputSimBindDiagnosticSubscription.constructor != constructor ? null : new TLGen_InputSimBindDiagnosticSubscription();
        return TLdeserialize("inputSimBindDiagnosticSubscription", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputSimBindDiagnosticSubscription";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        subscription_id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            slot_index = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            sim_state = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            home_mcc_mnc = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, home_mcc_mnc != null);
        stream.writeInt32(flags);
        stream.writeInt32(subscription_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(slot_index);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(sim_state);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(home_mcc_mnc);
        }
    }
}
