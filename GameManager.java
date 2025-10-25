import java.util.*;

public class GameManager {
    private int angkaBenar;
    private int kesempatan;
    private int maxKesempatan;
    private boolean gameBerjalan;
    private Set<Integer> tebakanSebelumnya = new HashSet<>();
    private Pemain pemain;
    private static List<String> leaderboard = new ArrayList<>();

    public void mulaiGame(Pemain pemain, String tingkatKesulitan) {
        this.pemain = pemain;
        this.tebakanSebelumnya.clear();
        this.gameBerjalan = true;

        if (tingkatKesulitan.startsWith("Mudah")) {
            pemain = new Pemain(pemain.getNama(), 10);
            maxKesempatan = 5;
        } else if (tingkatKesulitan.startsWith("Sedang")) {
            pemain = new Pemain(pemain.getNama(), 50);
            maxKesempatan = 10;
        } else {
            pemain = new Pemain(pemain.getNama(), 100);
            maxKesempatan = 20;
        }

        angkaBenar = new Random().nextInt(pemain.getBatasTinggi()) + 1;
        kesempatan = maxKesempatan;
    }

    public String prosesTebakan(String input) {
        if (!gameBerjalan) return "";

        try {
            int tebakan = Integer.parseInt(input);
            if (tebakan < 1 || tebakan > pemain.getBatasTinggi()) {
                return "⚠️ Harus antara 1 - " + pemain.getBatasTinggi();
            }

            if (tebakanSebelumnya.contains(tebakan)) {
                return "⚠️ Angka sudah ditebak!";
            }

            tebakanSebelumnya.add(tebakan);
            pemain.tambahPercobaan();
            kesempatan--;

            if (tebakan == angkaBenar) {
                gameBerjalan = false;
                leaderboard.add(pemain.getNama() + " (" + pemain.getBatasTinggi() + ") - " + pemain.getPercobaan() + "x percobaan");
                return "🎉 BENAR! Hebat, " + pemain.getNama() + "!";
            }

            if (kesempatan <= 0) {
                gameBerjalan = false;
                return "💀 GAME OVER! Angka: " + angkaBenar;
            }

            return (tebakan < angkaBenar) ? "⬇️ Terlalu kecil!" : "⬆️ Terlalu besar!";
        } catch (NumberFormatException e) {
            return "⚠️ Masukkan angka valid!";
        }
    }

    public boolean isGameBerjalan() {
        return gameBerjalan;
    }

    public int getKesempatan() {
        return kesempatan;
    }

    public List<String> getLeaderboard() {
        return leaderboard;
    }

    public int getAngkaBenar() {
        return angkaBenar;
    }

    public void resetGame() {
        gameBerjalan = false;
    }
}
