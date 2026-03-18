import javax.naming.ldap.Control;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ControleVolume a = ControleVolume.getInstance();
        ControleVolume b = ControleVolume.getInstance();
        System.out.println("Mesma instância?" + (a == b));

        BotaoFisicoVolume botao = new BotaoFisicoVolume();
        PlayerMusica player = new PlayerMusica();
        Alarme alarme = new Alarme();

        player.mostrarVolume();
        botao.pressionarMais();
        botao.pressionarMais();
        player.mostrarVolume();

        alarme.tocar();
        player.mostrarVolume();

        ControleVolume.getInstance().mutar();
        player.mostrarVolume();

        ControleVolume.getInstance().setVolume(95);
        botao.pressionarMais();
        botao.pressionarMais();

        player.mostrarVolume();
    }
}