package ma.glsid.designpatterns.adapter.contract;

/** Interface utilisée par les périphériques HDMI. */
public interface HDMI {
    void view(byte[] data);
}
