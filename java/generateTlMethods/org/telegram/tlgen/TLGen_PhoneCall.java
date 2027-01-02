// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_PhoneCall extends TLObject {
    public boolean p2p_allowed;
    public long id;
    public long access_hash;
    public int date;
    public long admin_id;
    public long participant_id;
    public byte[] g_a_or_b;
    public long key_fingerprint;
    public TLGen_PhoneCallProtocol protocol;
    public ArrayList<TLGen_PhoneConnection> connections = new ArrayList<>();
    public boolean need_rating;
    public boolean need_debug;
    public boolean video;
    public boolean conference_supported;
    public TLGen_PhoneCallDiscardReason reason;
    public byte[] g_a_hash;
    public byte[] g_b;
    public int receive_date;
    public TLGen_DataJSON custom_parameters;

    public static TLGen_PhoneCall TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PhoneCall", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PhoneCall fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PhoneCall_phoneCall.constructor:
                return new TLGen_PhoneCall_phoneCall();
            case TLGen_PhoneCall_phoneCall_layer176.constructor:
                return new TLGen_PhoneCall_phoneCall_layer176();
            case TLGen_PhoneCall_phoneCallAccepted.constructor:
                return new TLGen_PhoneCall_phoneCallAccepted();
            case TLGen_PhoneCall_phoneCallDiscarded.constructor:
                return new TLGen_PhoneCall_phoneCallDiscarded();
            case TLGen_PhoneCall_phoneCallEmpty.constructor:
                return new TLGen_PhoneCall_phoneCallEmpty();
            case TLGen_PhoneCall_phoneCallRequested.constructor:
                return new TLGen_PhoneCall_phoneCallRequested();
            case TLGen_PhoneCall_phoneCallWaiting.constructor:
                return new TLGen_PhoneCall_phoneCallWaiting();
        }
        return null;
    }
}
