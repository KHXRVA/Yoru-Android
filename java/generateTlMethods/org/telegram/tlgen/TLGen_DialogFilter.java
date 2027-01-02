// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_DialogFilter extends TLObject {
    public int flags;
    public boolean contacts;
    public boolean non_contacts;
    public boolean groups;
    public boolean broadcasts;
    public boolean bots;
    public boolean exclude_muted;
    public boolean exclude_read;
    public boolean exclude_archived;
    public boolean title_noanimate;
    public int id;
    public TLRPC.TL_textWithEntities title = new TLRPC.TL_textWithEntities();
    public ArrayList<TLGen_InputPeer> pinned_peers = new ArrayList<>();
    public ArrayList<TLGen_InputPeer> include_peers = new ArrayList<>();
    public ArrayList<TLGen_InputPeer> exclude_peers = new ArrayList<>();
    public boolean has_my_invites;
    public int color;
    public String emoticon;

    public static TLGen_DialogFilter TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("DialogFilter", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_DialogFilter fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_DialogFilter_dialogFilter.constructor:
                return new TLGen_DialogFilter_dialogFilter();
            case TLRPC.TL_dialogFilter_layer195.constructor:
                return new TLRPC.TL_dialogFilter_layer195();
            case TLRPC.TL_dialogFilter_layer175.constructor:
                return new TLRPC.TL_dialogFilter_layer175();
            case TLGen_DialogFilter_dialogFilterChatlist.constructor:
                return new TLGen_DialogFilter_dialogFilterChatlist();
            case TLRPC.TL_dialogFilterChatlist_layer195.constructor:
                return new TLRPC.TL_dialogFilterChatlist_layer195();
            case TLRPC.TL_dialogFilterChatlist_layer175.constructor:
                return new TLRPC.TL_dialogFilterChatlist_layer175();
            case TLGen_DialogFilter_dialogFilterDefault.constructor:
                return new TLGen_DialogFilter_dialogFilterDefault();
        }
        return null;
    }
}
