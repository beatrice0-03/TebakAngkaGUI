import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TebakAngkaGUI extends JFrame {
    private JTextField inputNama, inputTebakan;
    private JLabel labelInfo, labelKesempatan, labelStatus;
    private JButton tombolMulai, tombolTebak;
    private JComboBox<String> comboKesulitan;
    private JTextArea areaLeaderboard;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    private GameManager gameManager = new GameManager();
    private Pemain pemain;

    public TebakAngkaGUI() {
        setTitle("🎯 Tebak Angka Challenge!");
        setSize(480, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Warna & Font
        Color primary = new Color(0, 153, 255);
        Color accent = new Color(255, 204, 0);
        Color success = new Color(0, 200, 100);
        Color danger = new Color(255, 80, 80);
        Font fontJudul = new Font("Poppins", Font.BOLD, 22);
        Font fontNormal = new Font("Poppins", Font.PLAIN, 14);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        add(mainPanel);

        // START PANEL
        JPanel panelAwal = new JPanel(new GridLayout(6, 1, 10, 10));
        panelAwal.setBackground(new Color(0, 0, 51));
        panelAwal.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("🎯 Tebak Angka Challenge", SwingConstants.CENTER);
        title.setFont(fontJudul);
        title.setForeground(accent);
        panelAwal.add(title);

        JLabel lblNama = new JLabel("Masukkan Nama Pemain:", SwingConstants.CENTER);
        lblNama.setForeground(Color.WHITE);
        lblNama.setFont(fontNormal);
        panelAwal.add(lblNama);

        inputNama = new JTextField();
        inputNama.setFont(fontNormal);
        panelAwal.add(inputNama);

        JLabel lblKesulitan = new JLabel("Pilih Tingkat Kesulitan:", SwingConstants.CENTER);
        lblKesulitan.setForeground(Color.WHITE);
        lblKesulitan.setFont(fontNormal);
        panelAwal.add(lblKesulitan);

        comboKesulitan = new JComboBox<>(new String[]{"Mudah (1-10)", "Sedang (1-50)", "Sulit (1-100)"});
        comboKesulitan.setFont(fontNormal);
        panelAwal.add(comboKesulitan);

        tombolMulai = buatTombol("▶ Mulai Game", primary, Color.WHITE);
        panelAwal.add(tombolMulai);

        mainPanel.add(panelAwal, "start");

        // GAME PANEL
        JPanel panelGame = new JPanel(new GridLayout(7, 1, 10, 10));
        panelGame.setBackground(new Color(10, 15, 60));
        panelGame.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        labelInfo = new JLabel("Tebak angka antara 1 - 100", SwingConstants.CENTER);
        labelInfo.setFont(fontNormal);
        labelInfo.setForeground(accent);
        panelGame.add(labelInfo);

        labelKesempatan = new JLabel("Kesempatan: ", SwingConstants.CENTER);
        labelKesempatan.setForeground(Color.WHITE);
        panelGame.add(labelKesempatan);

        JLabel lblInput = new JLabel("Masukkan Tebakanmu:", SwingConstants.CENTER);
        lblInput.setForeground(Color.WHITE);
        panelGame.add(lblInput);

        inputTebakan = new JTextField();
        inputTebakan.setFont(fontNormal);
        panelGame.add(inputTebakan);

        tombolTebak = buatTombol("Tebak Sekarang!", success, Color.WHITE);
        panelGame.add(tombolTebak);

        labelStatus = new JLabel("", SwingConstants.CENTER);
        labelStatus.setFont(new Font("Poppins", Font.BOLD, 14));
        labelStatus.setForeground(Color.WHITE);
        panelGame.add(labelStatus);

        mainPanel.add(panelGame, "game");

        // LEADERBOARD PANEL
        JPanel panelLeaderboard = new JPanel(new BorderLayout());
        panelLeaderboard.setBackground(new Color(20, 0, 60));
        panelLeaderboard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel judulLeaderboard = new JLabel("🏆 LEADERBOARD 🏆", SwingConstants.CENTER);
        judulLeaderboard.setFont(fontJudul);
        judulLeaderboard.setForeground(accent);
        panelLeaderboard.add(judulLeaderboard, BorderLayout.NORTH);

        areaLeaderboard = new JTextArea();
        areaLeaderboard.setEditable(false);
        areaLeaderboard.setFont(new Font("Consolas", Font.PLAIN, 13));
        areaLeaderboard.setBackground(new Color(230, 230, 255));
        areaLeaderboard.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelLeaderboard.add(new JScrollPane(areaLeaderboard), BorderLayout.CENTER);

        JPanel bawah = new JPanel(new GridLayout(1, 2, 10, 10));
        JButton btnKembali = buatTombol("⬅ Kembali", primary, Color.WHITE);
        JButton btnExit = buatTombol("❌ Keluar", danger, Color.WHITE);
        bawah.add(btnKembali);
        bawah.add(btnExit);
        panelLeaderboard.add(bawah, BorderLayout.SOUTH);

        mainPanel.add(panelLeaderboard, "leaderboard");

        // ACTION LISTENERS
        tombolMulai.addActionListener(e -> mulaiGame());
        tombolTebak.addActionListener(e -> prosesTebakan());
        inputTebakan.addActionListener(e -> prosesTebakan());
        btnKembali.addActionListener(e -> cardLayout.show(mainPanel, "start"));
        btnExit.addActionListener(e -> System.exit(0));

        cardLayout.show(mainPanel, "start");
    }

    private JButton buatTombol(String teks, Color bg, Color fg) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("Poppins", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(bg.brighter());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bg);
            }
        });
        return btn;
    }

    private void mulaiGame() {
        String nama = inputNama.getText().trim();
        if (nama.isEmpty() || nama.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong atau hanya angka!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String tingkat = (String) comboKesulitan.getSelectedItem();
        pemain = new Pemain(nama, 10);
        gameManager.mulaiGame(pemain, tingkat);

        labelInfo.setText("Tebak angka antara 1 - " + pemain.getBatasTinggi());
        labelKesempatan.setText("Kesempatan tersisa: " + gameManager.getKesempatan());
        labelStatus.setText("");
        inputTebakan.setText("");
        cardLayout.show(mainPanel, "game");
        inputTebakan.requestFocusInWindow();
    }

    private void prosesTebakan() {
        if (!gameManager.isGameBerjalan()) return;

        String hasil = gameManager.prosesTebakan(inputTebakan.getText().trim());
        labelStatus.setText(hasil);
        inputTebakan.setText("");
        labelKesempatan.setText("Kesempatan tersisa: " + gameManager.getKesempatan());

        if (hasil.contains("BENAR") || hasil.contains("GAME OVER")) {
            tampilkanLeaderboard();
            JOptionPane.showMessageDialog(this, hasil.contains("BENAR") ?
                    "Selamat " + pemain.getNama() + "!\nAngka benar: " + gameManager.getAngkaBenar() :
                    "GAME OVER!\nAngka yang benar adalah " + gameManager.getAngkaBenar());
            cardLayout.show(mainPanel, "leaderboard");
        }
    }

    private void tampilkanLeaderboard() {
        areaLeaderboard.setText("");
        if (gameManager.getLeaderboard().isEmpty()) {
            areaLeaderboard.append("Belum ada pemain menang.\n");
        } else {
            for (String s : gameManager.getLeaderboard()) {
                areaLeaderboard.append(s + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TebakAngkaGUI().setVisible(true));
    }
}
