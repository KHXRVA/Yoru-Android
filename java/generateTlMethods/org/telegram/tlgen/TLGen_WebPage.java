// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_WebPage extends TLObject {
    public int flags;
    public boolean video_cover_photo;
    public long id;
    public String url;
    public String display_url;
    public int hash;
    public String type;
    public String site_name;
    public String title;
    public String description;
    public TLRPC.Photo photo;
    public String embed_url;
    public int embed_width;
    public int embed_height;
    public String author;
    public TLRPC.Document document;
    public TLGen_Page cached_page;
    public int date;
    public ArrayList<TLRPC.WebPageAttribute> attributes = new ArrayList<>();
    public String displayedText;

    public static TLGen_WebPage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("WebPage", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_WebPage fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_WebPage_webPage.constructor:
                return new TLGen_WebPage_webPage();
            case TLGen_WebPage_webPage_layer104.constructor:
                return new TLGen_WebPage_webPage_layer104();
            case TLRPC.TL_webPage_layer107.constructor:
                return new TLRPC.TL_webPage_layer107();
            case TLRPC.TL_webPage_layer58.constructor:
                return new TLRPC.TL_webPage_layer58();
            case TLRPC.TL_webPage_old.constructor:
                return new TLRPC.TL_webPage_old();
            case TLRPC.TL_webPageUrlPending.constructor:
                return new TLRPC.TL_webPageUrlPending();
            case TLGen_WebPage_webPageEmpty.constructor:
                return new TLGen_WebPage_webPageEmpty();
            case TLGen_WebPage_webPageEmpty_layer165.constructor:
                return new TLGen_WebPage_webPageEmpty_layer165();
            case TLGen_WebPage_webPageNotModified.constructor:
                return new TLGen_WebPage_webPageNotModified();
            case TLGen_WebPage_webPageNotModified_layer110.constructor:
                return new TLGen_WebPage_webPageNotModified_layer110();
            case TLGen_WebPage_webPagePending.constructor:
                return new TLGen_WebPage_webPagePending();
            case TLGen_WebPage_webPagePending_layer165.constructor:
                return new TLGen_WebPage_webPagePending_layer165();
        }
        return null;
    }
}
