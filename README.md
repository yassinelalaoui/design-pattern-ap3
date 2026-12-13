# Adapter — VGA et HDMI

Cette application console reprend la démonstration du pattern Adapter avec un ordinateur qui n’accepte que VGA, alors qu’un téléviseur ne comprend que HDMI.

Le projet montre successivement :

- des périphériques VGA branchés directement à l’unité centrale ;
- un adaptateur par composition, qui convertit un texte VGA en tableau d’octets HDMI ;
- un vidéoprojecteur compatible avec VGA et HDMI, utilisable directement ou derrière l’adaptateur ;
- une seconde variante par héritage, qui adapte VGA en héritant du téléviseur.

## Lancer la démonstration

Avec Java 21 et Maven :

```powershell
mvn compile exec:java
```

L’ordre des messages dans la console permet de suivre le chemin entre l’unité centrale, l’adaptateur et chaque périphérique.
