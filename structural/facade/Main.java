public class Main {
    public static void main(String[] args) {
        // // Without a facade
        // DVDPlayer dvd = new DVDPlayer();
        // Projector projector = new Projector();
        // SoundSystem sound = new SoundSystem();
        // Lights lights = new Lights();

        // lights.dim();
        // projector.on();
        // sound.on();
        // dvd.play("Interstellar");


        // With a facade
        DVDPlayer dvd = new DVDPlayer();
        Projector projector = new Projector();
        SoundSystem sound = new SoundSystem();
        Lights lights = new Lights();

        lights.dim();
        projector.on();
        sound.on();
        dvd.play("Interstellar");
    }
}
