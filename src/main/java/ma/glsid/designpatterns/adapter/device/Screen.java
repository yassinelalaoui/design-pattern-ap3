package ma.glsid.designpatterns.adapter.device;

import ma.glsid.designpatterns.adapter.contract.VGA;

public final class Screen implements VGA {
    @Override
    public void print(String message) {
        System.out.println("Écran VGA : " + message);
    }
}
