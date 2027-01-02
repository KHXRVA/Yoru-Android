// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PhoneConnection extends TLObject {
    public boolean turn;
    public boolean stun;
    public long id;
    public String ip;
    public String ipv6;
    public int port;
    public String username;
    public String password;
    public byte[] peer_tag;
    public boolean tcp;

    public static TLGen_PhoneConnection TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PhoneConnection", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PhoneConnection fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PhoneConnection_phoneConnection.constructor:
                return new TLGen_PhoneConnection_phoneConnection();
            case TLGen_PhoneConnection_phoneConnectionWebrtc.constructor:
                return new TLGen_PhoneConnection_phoneConnectionWebrtc();
        }
        return null;
    }
}
