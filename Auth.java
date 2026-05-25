package lk8pemlan;

public class Auth {
    private static final String FILE = "akun.txt";

    private final String defaultUser = "Hanif";
    private final String adminUser = "admin";
    private final String passwordDefault = "123";
    private final String passwordAdmin = "123";

    private boolean isLoggedIn = false;
    private String roleSaatIni = "";

    public boolean authenticate(String username, String password) {
        if (username.equals(defaultUser) && password.equals(passwordDefault)) {
            isLoggedIn = true;
            roleSaatIni = "default";
            return true;
        }

        if (username.equals(adminUser) && password.equals(passwordAdmin)) {
            isLoggedIn = true;
            roleSaatIni = "admin";
            return true;
        }

        FileHandler file = new FileHandler(FILE);
        for (String baris : file.baca()) {
            String[] p = baris.split("\\|");
            if (p.length == 3) {
                if (p[0].equals(username) && p[1].equals(password)) {
                    isLoggedIn = true;
                    roleSaatIni = p[2];
                    return true;
                }
            }
        }

        return false;
    }

    public static void daftar(String username, String password, String role) throws Exception {
        if (username.isEmpty() || password.isEmpty()) {
            throw new Exception("Username dan password tidak boleh kosong!");
        }

        if (!role.equals("admin") && !role.equals("default")) {
            role = "default";
        }

        if (username.equalsIgnoreCase("Hanif") || username.equalsIgnoreCase("admin")) {
            throw new Exception("Username sudah dipakai!");
        }

        FileHandler file = new FileHandler(FILE);
        for (String baris : file.baca()) {
            String[] p = baris.split("\\|");
            if (p.length == 3 && p[0].equalsIgnoreCase(username)) {
                throw new Exception("Username '" + username + "' sudah dipakai!");
            }
        }

        file.tulis(username + "|" + password + "|" + role);
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public String getRole() {
        return roleSaatIni;
    }

    public void logout() {
        isLoggedIn = false;
        roleSaatIni = "";
    }
}
