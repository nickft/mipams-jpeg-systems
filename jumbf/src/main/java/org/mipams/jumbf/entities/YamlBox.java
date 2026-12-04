package org.mipams.jumbf.entities;

public class YamlBox extends MemoryBox {

    public static int TYPE_ID = 0x79616D6C;
    public static String TYPE = "yaml";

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
        return "YamlBox(" + super.toString() + ")";
    }
}
