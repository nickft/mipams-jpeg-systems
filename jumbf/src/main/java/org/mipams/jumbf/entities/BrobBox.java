package org.mipams.jumbf.entities;

public class BrobBox extends FileBox {

    public static int TYPE_ID = 0x62726F62;
    public static String TYPE = "brob";

    @Override
    public int getTypeId() {
        return TYPE_ID;
    }

    @Override
    public String getType() {
        return TYPE;
    }

    @Override
    public String toString() {
        return "BrobBox(" + super.toString() + ")";
    }
}