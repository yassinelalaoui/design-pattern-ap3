package ma.glsid.designpatterns.adapter.computer;

import ma.glsid.designpatterns.adapter.contract.VGA;

/** L’ordinateur ne connaît que le contrat VGA. */
public final class CentralUnit {
    private VGA display;

    public void setVGA(VGA display) {
        this.display = display;
    }

    public void print(String message) {
        if (display == null) {
            throw new IllegalStateException("Aucun périphérique VGA n’est branché.");
        }
        System.out.println("Unité centrale : envoi du message.");
        display.print(message);
    }
}
