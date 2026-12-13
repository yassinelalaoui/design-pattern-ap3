package ma.glsid.designpatterns.adapter.device;

import java.nio.charset.StandardCharsets;
import ma.glsid.designpatterns.adapter.contract.HDMI;

public class Television implements HDMI {
    @Override
    public void view(byte[] data) {
        String message = new String(data, StandardCharsets.UTF_8);
        System.out.println("Téléviseur HDMI : " + message);
    }
}
