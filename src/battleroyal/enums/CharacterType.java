package battleroyal.enums;

public enum CharacterType {
    EVA(0),
    ELISEO(1),
    KARLA(2),
    KAUE(3),
    GALILEA(4),
    GONZY(5);

    private final int id;

    CharacterType(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
