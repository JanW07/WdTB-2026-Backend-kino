package pl.wsb.kino.hall.application;

public class HallNotFoundException extends RuntimeException {

    public HallNotFoundException(Long id) {
        super("Hall not found for id: " + id);
    }
}
