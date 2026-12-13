package ma.glsid.designpatterns.adapter.adapter;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import ma.glsid.designpatterns.adapter.contract.HDMI;
import ma.glsid.designpatterns.adapter.contract.VGA;

/** Adapts VGA for the computer and delegates to HDMI. */
public final class HdmiVgaAdapter implements VGA {
    private final HDMI hdmiDevice;

    public HdmiVgaAdapter(HDMI hdmiDevice) {
        this.hdmiDevice = Objects.requireNonNull(hdmiDevice, "The HDMI device is required.");
    }

    @Override
    public void print(String message) {
        System.out.println("Adaptateur VGA/HDMI : conversion du texte en octets.");
        hdmiDevice.view(message.getBytes(StandardCharsets.UTF_8));
    }
}
