package ma.glsid.designpatterns.adapter.device;

import java.nio.charset.StandardCharsets;
import ma.glsid.designpatterns.adapter.contract.HDMI;
import ma.glsid.designpatterns.adapter.contract.VGA;

/** Périphérique qui accepte lui-même les deux interfaces. */
public final class SuperProjector implements VGA, HDMI {
    @Override
    public void print(String message) {
        System.out.println("Super vidéoprojecteur via VGA : " + message);
    }

    @Override
    public void view(byte[] data) {
        String message = new String(data, StandardCharsets.UTF_8);
        System.out.println("Super vidéoprojecteur via HDMI : " + message);
    }
}
