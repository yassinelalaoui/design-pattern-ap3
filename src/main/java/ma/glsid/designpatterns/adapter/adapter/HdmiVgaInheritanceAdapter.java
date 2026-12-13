package ma.glsid.designpatterns.adapter.adapter;

import java.nio.charset.StandardCharsets;
import ma.glsid.designpatterns.adapter.contract.VGA;
import ma.glsid.designpatterns.adapter.device.Television;

/** Adaptateur de classe : hérite du téléviseur et expose son contrat en VGA. */
public final class HdmiVgaInheritanceAdapter extends Television implements VGA {
    @Override
    public void print(String message) {
        System.out.println("Adaptateur VGA/HDMI par héritage : conversion du texte en octets.");
        super.view(message.getBytes(StandardCharsets.UTF_8));
    }
}
