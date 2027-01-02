// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_MessageFwdHeader extends TLObject {
    public int flags;
    public boolean imported;
    public boolean saved_out;
    public TLGen_Peer from_id;
    public String from_name;
    public int date;
    public int channel_post;
    public String post_author;
    public TLGen_Peer saved_from_peer;
    public int saved_from_msg_id;
    public TLGen_Peer saved_from_id;
    public String saved_from_name;
    public int saved_date;
    public String psa_type;

    public static TLGen_MessageFwdHeader TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MessageFwdHeader", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MessageFwdHeader fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MessageFwdHeader_messageFwdHeader.constructor:
                return new TLGen_MessageFwdHeader_messageFwdHeader();
            case TLGen_MessageFwdHeader_messageFwdHeader_layer169.constructor:
                return new TLGen_MessageFwdHeader_messageFwdHeader_layer169();
            case TLRPC.TL_messageFwdHeader_layer118.constructor:
                return new TLRPC.TL_messageFwdHeader_layer118();
            case TLRPC.TL_messageFwdHeader_layer112.constructor:
                return new TLRPC.TL_messageFwdHeader_layer112();
            case TLRPC.TL_messageFwdHeader_layer96.constructor:
                return new TLRPC.TL_messageFwdHeader_layer96();
            case TLRPC.TL_messageFwdHeader_layer72.constructor:
                return new TLRPC.TL_messageFwdHeader_layer72();
            case TLRPC.TL_messageFwdHeader_layer68.constructor:
                return new TLRPC.TL_messageFwdHeader_layer68();
        }
        return null;
    }
}
