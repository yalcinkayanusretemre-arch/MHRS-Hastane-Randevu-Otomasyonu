
package com.mhrs.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:sqlserver://localhost:14330;"
            + "databaseName=MHRS_DB;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    private static final String USER = "mhrs_app";

    private static final String PASSWORD =
            "Mhrs2026!GucluSifre";

    public static Connection getConnection() {

        try {

            Connection connection =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("MHRS VERITABANI BAGLANTISI BASARILI!");

            return connection;

        } catch (SQLException e) {

            System.out.println("VERITABANI BAGLANTI HATASI!");
            e.printStackTrace();

            return null;
        }
    }
}
