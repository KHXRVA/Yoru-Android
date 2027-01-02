// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_phone;

import java.util.ArrayList;

public abstract class TLGen_PhoneCallProtocol extends TLObject {
    public int flags;
    public boolean udp_p2p;
    public boolean udp_reflector;
    public int min_layer;
    public int max_layer;
    public ArrayList<String> library_versions = new ArrayList<>();

    public static TLGen_PhoneCallProtocol TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PhoneCallProtocol", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PhoneCallProtocol fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PhoneCallProtocol_phoneCallProtocol.constructor:
                return new TLGen_PhoneCallProtocol_phoneCallProtocol();
            case TL_phone.TL_phoneCallProtocol_layer110.constructor:
                return new TL_phone.TL_phoneCallProtocol_layer110();
        }
        return null;
    }
}
