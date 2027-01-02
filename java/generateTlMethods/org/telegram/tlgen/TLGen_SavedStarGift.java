// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

import java.util.ArrayList;

public abstract class TLGen_SavedStarGift extends TLObject {
    public int flags;
    public boolean name_hidden;
    public boolean unsaved;
    public boolean refunded;
    public boolean can_upgrade;
    public boolean pinned_to_top;
    public boolean upgrade_separate;
    public TLGen_Peer from_id;
    public int date;
    public TL_stars.StarGift gift;
    public TLRPC.TL_textWithEntities message;
    public int msg_id;
    public long saved_id;
    public long convert_stars;
    public long upgrade_stars;
    public int can_export_at;
    public long transfer_stars;
    public int can_transfer_at;
    public int can_resell_at;
    public ArrayList<Integer> collection_id = new ArrayList<>();
    public String prepaid_upgrade_hash;
    public long drop_original_details_stars;
    public int gift_num;
    public int can_craft_at;

    public static TLGen_SavedStarGift TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("SavedStarGift", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_SavedStarGift fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_SavedStarGift_savedStarGift.constructor:
                return new TLGen_SavedStarGift_savedStarGift();
            case TLGen_SavedStarGift_savedStarGift_layer221.constructor:
                return new TLGen_SavedStarGift_savedStarGift_layer221();
            case TLGen_SavedStarGift_savedStarGift_layer219.constructor:
                return new TLGen_SavedStarGift_savedStarGift_layer219();
            case TLGen_SavedStarGift_savedStarGift_layer214.constructor:
                return new TLGen_SavedStarGift_savedStarGift_layer214();
            case TLGen_SavedStarGift_savedStarGift_layer211.constructor:
                return new TLGen_SavedStarGift_savedStarGift_layer211();
            case TLGen_SavedStarGift_savedStarGift_layer209.constructor:
                return new TLGen_SavedStarGift_savedStarGift_layer209();
            case TLGen_SavedStarGift_savedStarGift_layer202.constructor:
                return new TLGen_SavedStarGift_savedStarGift_layer202();
            case TL_stars.TL_savedStarGift_layer221_2.constructor:
                return new TL_stars.TL_savedStarGift_layer221_2();
        }
        return null;
    }
}
