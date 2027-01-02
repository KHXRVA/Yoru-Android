// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_AttachMenuBot extends TLObject {
    public int flags;
    public boolean inactive;
    public boolean has_settings;
    public boolean request_write_access;
    public boolean show_in_attach_menu;
    public boolean show_in_side_menu;
    public boolean side_menu_disclaimer_needed;
    public long bot_id;
    public String short_name;
    public ArrayList<TLGen_AttachMenuPeerType> peer_types = new ArrayList<>();
    public ArrayList<TLGen_AttachMenuBotIcon> icons = new ArrayList<>();

    public static TLGen_AttachMenuBot TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("AttachMenuBot", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_AttachMenuBot fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_AttachMenuBot_attachMenuBot.constructor:
                return new TLGen_AttachMenuBot_attachMenuBot();
            case TLGen_AttachMenuBot_attachMenuBot_layer142.constructor:
                return new TLGen_AttachMenuBot_attachMenuBot_layer142();
            case TLRPC.TL_attachMenuBot_layer162.constructor:
                return new TLRPC.TL_attachMenuBot_layer162();
        }
        return null;
    }
}
