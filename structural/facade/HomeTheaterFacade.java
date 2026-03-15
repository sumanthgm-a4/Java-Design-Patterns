public class HomeTheaterFacade {

    private DVDPlayer dvd;
    private Projector projector;
    private SoundSystem sound;
    private Lights lights;

    HomeTheaterFacade(
        DVDPlayer dvd,
        Projector projector,
        SoundSystem sound,
        Lights lights
    ) {
        this.dvd = dvd;
        this.projector = projector;
        this.sound = sound;
        this.lights = lights;
    }

    void watchMovie(String movie) {
        lights.dim();
        projector.on();
        sound.on();
        dvd.play(movie);
    }
}