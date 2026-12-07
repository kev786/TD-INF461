package Patrons_De_structuration.adapter.exemple_2.modifie;

public class AdaptRectangle implements Icarre {
    private final Rectangle rect;

    public AdaptRectangle(Rectangle rect) {
        super();
        this.rect = rect;
    }

    @Override
    public float aire() {
        return rect.aire();
    }

    @Override
    public float perimetre() {
        return rect.perimetre();
    }

}
