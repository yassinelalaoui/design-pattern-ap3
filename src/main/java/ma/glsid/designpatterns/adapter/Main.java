package ma.glsid.designpatterns.adapter;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import ma.glsid.designpatterns.adapter.adapter.HdmiVgaAdapter;
import ma.glsid.designpatterns.adapter.adapter.HdmiVgaInheritanceAdapter;
import ma.glsid.designpatterns.adapter.computer.CentralUnit;
import ma.glsid.designpatterns.adapter.device.Projector;
import ma.glsid.designpatterns.adapter.device.Screen;
import ma.glsid.designpatterns.adapter.device.SuperProjector;
import ma.glsid.designpatterns.adapter.device.Television;

public final class Main {
    private Main() { }

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        CentralUnit computer = new CentralUnit();

        System.out.println("=== Connexions VGA directes ===");
        computer.setVGA(new Screen());
        computer.print("Bonjour depuis l’écran.");
        computer.setVGA(new Projector());
        computer.print("Bonjour depuis le vidéoprojecteur.");

        System.out.println("\n=== Téléviseur HDMI via l’adaptateur par composition ===");
        Television television = new Television();
        computer.setVGA(new HdmiVgaAdapter(television));
        computer.print("Bonsoir sur le téléviseur.");

        System.out.println("\n=== Périphérique compatible avec les deux interfaces ===");
        SuperProjector superProjector = new SuperProjector();
        computer.setVGA(superProjector);
        computer.print("Connexion directe en VGA.");
        computer.setVGA(new HdmiVgaAdapter(superProjector));
        computer.print("Connexion HDMI au travers de l’adaptateur.");

        System.out.println("\n=== Adaptateur par héritage ===");
        computer.setVGA(new HdmiVgaInheritanceAdapter());
        computer.print("Connexion au téléviseur par héritage.");
    }
}
