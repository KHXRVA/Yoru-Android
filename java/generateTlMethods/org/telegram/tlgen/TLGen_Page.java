// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

import java.util.ArrayList;

public abstract class TLGen_Page extends TLObject {
    public int flags;
    public boolean part;
    public boolean rtl;
    public boolean v2;
    public String url;
    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();
    public ArrayList<TLRPC.Photo> photos = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();
    public int views;
    public boolean web;
    public java.io.File local;

    public static TLGen_Page TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("Page", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_Page fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_Page_page.constructor:
                return new TLGen_Page_page();
            case TLGen_Page_page_layer110.constructor:
                return new TLGen_Page_page_layer110();
            case TL_iv.TL_page_layer88.constructor:
                return new TL_iv.TL_page_layer88();
            case TL_iv.TL_pagePart_layer82.constructor:
                return new TL_iv.TL_pagePart_layer82();
            case TL_iv.TL_pageFull_layer82.constructor:
                return new TL_iv.TL_pageFull_layer82();
            case TL_iv.TL_pagePart_layer67.constructor:
                return new TL_iv.TL_pagePart_layer67();
            case TL_iv.TL_pageFull_layer67.constructor:
                return new TL_iv.TL_pageFull_layer67();
        }
        return null;
    }
}
