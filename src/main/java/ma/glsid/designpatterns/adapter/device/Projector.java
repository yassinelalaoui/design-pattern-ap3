package ma.glsid.designpatterns.adapter.device;

import ma.glsid.designpatterns.adapter.contract.VGA;

public final class Projector implements VGA {
    @Override
    public void print(String message) {
        System.out.println("Vidéoprojecteur VGA : " + message);
    }
}
