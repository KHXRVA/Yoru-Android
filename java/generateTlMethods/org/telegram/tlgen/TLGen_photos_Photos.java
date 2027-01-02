// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_photos_Photos extends TLObject {
    public ArrayList<TLRPC.Photo> photos = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public int count;

    public static TLGen_photos_Photos TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("photos.Photos", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_photos_Photos fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_photos_Photos_photos.constructor:
                return new TLGen_photos_Photos_photos();
            case TLGen_photos_Photos_photosSlice.constructor:
                return new TLGen_photos_Photos_photosSlice();
        }
        return null;
    }
}
