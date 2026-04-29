public abstract class Forme {
    public abstract double aire();

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(aire=" + String.format("%.2f", aire()) + ")";
    }
}