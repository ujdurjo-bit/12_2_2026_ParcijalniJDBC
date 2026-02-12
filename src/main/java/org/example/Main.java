package org.example;

import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final DataSource dataSource = createDataSource();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\nMolimo odaberite opciju: ");
            System.out.println("1. Unesi polaznika");
            System.out.println("2. Unesi program");
            System.out.println("3. Upiši polaznika");
            System.out.println("4. Prebaci polaznika");
            System.out.println("5. Ispiši polaznike po programu");
            System.out.println("0. Izlaz");
            System.out.print("Izbor: ");

            int izbor = Integer.parseInt(sc.nextLine());

            switch (izbor) {
                case 1:
                    unesiPolaznika();
                    break;
                case 2:
                    unesiProgram();
                    break;
                case 3:
                    upisiPolaznika();
                    break;
                case 4:
                    prebaciPolaznika();
                    break;
                case 5:
                    ispisiPolaznike();
                    break;
                case 0:
                    System.out.println("Doviđenja!");
                    System.exit(0);
                default:
                    System.out.println("Neispravan odabir! Pokušajte ponovno!");

            }
        }
    }


    public static void unesiPolaznika() {
        System.out.print("Ime: ");
        String ime = sc.nextLine();
        System.out.print("Prezime: ");
        String prezime = sc.nextLine();


        try (Connection conn = dataSource.getConnection();
             CallableStatement stmt = conn.prepareCall("{call UnesiPolaznika(?, ?, ?)}")) {

            stmt.setString(1, ime);
            stmt.setString(2, prezime);
            stmt.registerOutParameter("@NoviID", Types.INTEGER);
            stmt.execute();

            System.out.println("Polaznik dodan! ID: " + stmt.getInt("@NoviID"));

        } catch (SQLException e) {
            System.err.println("Greška " + e.getMessage() + ", pri ispisu stavki prije promjene!");
        }
    }

    public static void unesiProgram() {
        System.out.print("Naziv: ");
        String naziv = sc.nextLine();
        System.out.print("CSVET: ");
        int csvet = Integer.parseInt(sc.nextLine());


        try (Connection conn = dataSource.getConnection();
             CallableStatement stmt = conn.prepareCall("{call UnesiProgramObrazovanja(?, ?, ?)}")) {

            stmt.setString(1, naziv);
            stmt.setInt(2, csvet);
            stmt.registerOutParameter("@NoviID", Types.INTEGER);
            stmt.execute();

            System.out.println("Program dodan! ID: " + stmt.getInt("@NoviID"));

        } catch (SQLException e) {
            System.err.println("Greška " + e.getMessage() + ", pri ispisu stavki prije promjene!");
        }
    }

    public static void upisiPolaznika() {
        System.out.print("ID polaznika: ");
        int poid = Integer.parseInt(sc.nextLine());
        System.out.print("ID programa: ");
        int prid = Integer.parseInt(sc.nextLine());


        try (Connection conn = dataSource.getConnection();
             CallableStatement stmt = conn.prepareCall("{call UpisiPolaznikaNaProgram(?, ?, ?)}")) {

            stmt.setInt(1, poid);
            stmt.setInt(2, prid);
            stmt.registerOutParameter("@NoviUpisID", Types.INTEGER);
            stmt.execute();

            System.out.println("Polaznik upisan! ID: " + stmt.getInt("@NoviUpisID"));

        } catch (SQLException e) {
            System.err.println("Greška " + e.getMessage() + ", pri ispisu stavki prije promjene!");
        }
    }

    public static void prebaciPolaznika() {
        System.out.print("ID polaznika: ");
        int poid = Integer.parseInt(sc.nextLine());
        System.out.print("ID starog programa: ");
        int stari = Integer.parseInt(sc.nextLine());
        System.out.print("ID novog programa: ");
        int novi = Integer.parseInt(sc.nextLine());

        try (Connection conn = dataSource.getConnection()) {
            conn.setAutoCommit(false);

            try (CallableStatement stmt = conn.prepareCall("{call PrebaciPolaznikaNaDrugiProgram(?, ?, ?, ?)}")) {
                stmt.setInt(1, poid);
                stmt.setInt(2, stari);
                stmt.setInt(3, novi);
                stmt.registerOutParameter("@NoviUpisID", Types.INTEGER);
                stmt.execute();

                System.out.println("Polaznik prebačen! ID upisa: " + stmt.getInt("@NoviUpisID"));
                conn.commit();
                System.out.println("Transakcija potvrđena!");
            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Transakcija poništena: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.err.println(" Greška spajanja: " + e.getMessage());
        }
    }

    public static void ispisiPolaznike() {
        System.out.print("ID programa: ");
        int prid = Integer.parseInt(sc.nextLine());

        try (Connection conn = dataSource.getConnection();
             CallableStatement stmt = conn.prepareCall("{call DohvatiPolaznikePoProgramu(?)}")) {

            stmt.setInt(1, prid);
            ResultSet rs = stmt.executeQuery();

            System.out.println("\nPOLAZNICI:");
            boolean ima = false;

            while (rs.next()) {
                ima = true;
                System.out.println(rs.getString("Ime") + " " + rs.getString("Prezime") + " : " +
                        rs.getString("NazivPrograma") + " | " + rs.getInt("CSVET") + " CSVET");
            }

            if (!ima) {
                System.out.println("Nema polaznika na ovom programu.");
            }

        } catch (SQLException e) {
            System.err.println("Greška: " + e.getMessage());
        }
    }


    //metoda spajanje na bazu
    private static DataSource createDataSource() {
        SQLServerDataSource ds = new SQLServerDataSource();
        ds.setServerName("localhost");
        ds.setDatabaseName("JavaAdv");
        ds.setUser("sa");
        ds.setPassword("SQL");
        ds.setEncrypt(false);
        return ds;

    }


}
