/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Jason
 */
public class User_session {
    private static int idUser;
    private static int idPengguna;
    private static String nama;
    private static String jabatan;

    public static void setSession(int idUser, int idPengguna, String nama, String jabatan) {
        User_session.idUser = idUser;
        User_session.idPengguna = idPengguna;   
        User_session.nama = nama;
        User_session.jabatan = jabatan;
    }

    public static int getIdUser() { return idUser; }
    public static int getIdPengguna() { return idPengguna; }
    public static String getNama() { return nama; }
    public static String getJabatan() { return jabatan; }

    public static void clearSession() {
        idUser = 0;
        idPengguna = 0;
        nama = null;
        jabatan = null;
    }
}
