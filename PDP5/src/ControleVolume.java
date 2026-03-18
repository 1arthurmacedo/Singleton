public class ControleVolume {
    private static final ControleVolume instance = new ControleVolume();
    private int volume;
    private ControleVolume() {
        this.volume = 50;
    }

    public static ControleVolume getInstance() {
        return instance;
    }

    public ControleVolume getInstace() {
        return instance;
    }

    public int getVolume() {
        return volume;
    }
    public void aumentar(int passo) {
        if (passo < 0) {
            throw new IllegalStateException("Passo deve ser > 0");
        }
        volume += passo;
        if (volume > 100) {
            volume = 100;
        }
    }
    public void diminuir(int passo) {
        if (passo < 0) {
            throw new IllegalStateException("Passo deve ser > 0");
        }
        volume -= passo;
        if (volume < 0) {
            volume = 0;
        }
    }
    public void mutar() {
        volume = 0;
    }
    public void setVolume(int novoVolume) {
        volume = novoVolume;
        if (volume < 0) {
            volume = 0;
        } else if (volume > 100) {
            volume = 100;
        }
    }
}
