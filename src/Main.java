import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int izbor;

        do {
            ispisiIzbornik();
            izbor = ucitajIzbor();

            switch (izbor) {
                case 1 -> dodajDrzavu();
                case 2 -> izmjeniDrzavu();
                case 3 -> izbrisiDrzavu();
                case 4 -> prikaziSveDrzave();
                case 5 -> System.out.println("Izlaz iz programa.");
                default -> System.out.println("Neispravan odabir.");
            }
        } while (izbor != 5);

    }


    // DataSource
    private static DataSource createDataSource() {
        SQLServerDataSource ds = new SQLServerDataSource();
        ds.setServerName("localhost");
        ds.setDatabaseName("AdventureWorksOBP");
        ds.setUser("sa");
        ds.setPassword("SQL");
        ds.setEncrypt(false);
        return ds;
    }

    // 1. Dodavanje nove drzave
    private static void dodajDrzavu() {
        DataSource dataSource = createDataSource();

        try (Connection connection = dataSource.getConnection()) {

            Statement stmt = connection.createStatement();

            System.out.println("Unesite naziv drzave koju zelite dodati: ");
            String novaDrzava = scanner.nextLine();

            int rowsAffected = stmt.executeUpdate("INSERT INTO Drzava VALUES ('" + novaDrzava + "')");

            if (rowsAffected == 1) {
                System.out.println("Drzava uspješno dodana.");
            } else {
                System.out.println("Upit nije bio uspjesan.");
            }

            stmt.close();
            connection.close();

        } catch (SQLException e) {
            System.out.println("Greska pri spajanju na bazu.");
            e.printStackTrace();
        }

    }

    // 2. Izmjena postojece drzave
    private static void izmjeniDrzavu() {

        DataSource dataSource = createDataSource();

        try (Connection connection = dataSource.getConnection()) {

            System.out.println("Uspjesno ste spojeni na bazu! (Izmjeni drzavu)");
            Statement stmt = connection.createStatement();

            // ispis drzava
            ResultSet resultSet = stmt.executeQuery("SELECT IDDrzava, Naziv FROM Drzava");

            while (resultSet.next()) {
                System.out.printf("%d %s\n", resultSet.getInt("IDDrzava"), resultSet.getString("Naziv"));
            }

            // unos nove drzave za izmjeniti
            System.out.println("Unesite ID drzave koju zelite izmjeniti: ");
            int idDrzave = Integer.parseInt(scanner.nextLine());

            System.out.println("Unesite naziv drzave za izmjenu: ");
            String izmjenjenaDrzava = scanner.nextLine();

            if (idDrzave > 3) {
                int rowsAffected = stmt.executeUpdate("UPDATE Drzava SET Naziv='" + izmjenjenaDrzava + "' WHERE IDDrzava=" + idDrzave);

                if (rowsAffected == 1) {
                    System.out.println("Drzava s ID-em " + idDrzave + " uspješno izmjenjena u " + izmjenjenaDrzava + ".");
                } else {
                    System.out.println("Upit nije bio uspjesan.");
                }
            } else {
                System.out.println("Neispravan unos. Unesite ID drzave veci od 3.");
            }

            resultSet.close();
            stmt.close();
            connection.close();

        } catch (SQLException e) {
            System.out.println("Greska pri spajanju na bazu.");
            e.printStackTrace();
        }
    }

    // 3. Brisanje postojece drzave
    private static void izbrisiDrzavu() {
        DataSource dataSource = createDataSource();

        try (Connection connection = dataSource.getConnection()) {

            System.out.println("Uspjesno ste spojeni na bazu! (Izbrisi drzavu)");
            Statement stmt = connection.createStatement();

            // ispis drzava
            ResultSet resultSet = stmt.executeQuery("SELECT IDDrzava, Naziv FROM Drzava");

            while (resultSet.next()) {
                System.out.printf("%d %s\n", resultSet.getInt("IDDrzava"), resultSet.getString("Naziv"));
            }

            // unos ID-a drzave za izbrisati
            System.out.println("Unesite ID drzave koju zelite izbrisati: ");
            int idDrzave = Integer.parseInt(scanner.nextLine());

            if (idDrzave > 3) {
                int rowsAffected = stmt.executeUpdate("DELETE FROM Drzava WHERE IDDrzava=" + idDrzave);
                if (rowsAffected == 1) {
                    System.out.println("Drzava s ID-em " + idDrzave + " uspješno izbrisana.");
                } else {
                    System.out.println("Upit nije bio uspjesan.");
                }
            } else {
                System.out.println("Neispravan unos. Unesite ID drzave veci od 3.");
            }

            resultSet.close();
            stmt.close();
            connection.close();

        } catch (SQLException e) {
            System.out.println("Greska pri spajanju na bazu.");
            e.printStackTrace();
        }

    }

    // 4. Prikaz svih drzava sortiranih po nazivu
    private static void prikaziSveDrzave() {
        DataSource dataSource = createDataSource();

        try (Connection connection = dataSource.getConnection()) {

            System.out.println("Uspjesno ste spojeni na bazu! (Prikazi sve drzave)");
            Statement stmt = connection.createStatement();

            ResultSet resultSet = stmt.executeQuery("SELECT IDDrzava, Naziv FROM Drzava ORDER BY Naziv");

            while (resultSet.next()) {
                System.out.printf("%d %s\n", resultSet.getInt("IDDrzava"), resultSet.getString("Naziv"));
            }

            resultSet.close();
            stmt.close();
            connection.close();

        } catch (SQLException e) {
            System.out.println("Greska pri spajanju na bazu.");
            e.printStackTrace();
        }
    }


    // Ispis izbornika
    private static void ispisiIzbornik() {
        System.out.println("\n--- IZBORNIK ---");
        System.out.println("1. Unos nove drzave");
        System.out.println("2. Izmjena postojece drzave");
        System.out.println("3. Brisanje postojece drzave");
        System.out.println("4. Prikaz svih drzava");
        System.out.println("5. Izlaz");
    }

    // Ucitavanje izbora
    private static int ucitajIzbor() {
        while (true) {
            System.out.print("Odabir: ");
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Neispravan unos. Unesite broj.");
            }
        }
    }

}