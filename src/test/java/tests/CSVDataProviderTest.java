package tests;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CSVDataProviderTest {

    @DataProvider(name = "csvData")
    public Object[][] getCSVData() throws IOException {

        List<Object[]> dataList = new ArrayList<>();

        InputStream input =
                getClass().getClassLoader()
                        .getResourceAsStream("loginData.csv");

        if (input == null) {
            throw new IOException("loginData.csv not found");
        }

        try (BufferedReader reader =
                     new BufferedReader(new InputStreamReader(input))) {

            String line;

            // Skip the header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] values = line.split(",", -1);

                if (values.length != 3) {
                    throw new IOException("Invalid CSV row: " + line);
                }

                String username = values[0].trim();

                String password = values[1].trim();

                boolean expectedResult =
                        Boolean.parseBoolean(values[2].trim());

                dataList.add(new Object[]{
                        username,
                        password,
                        expectedResult
                });
            }
        }

        return dataList.toArray(new Object[0][]);
    }

    @Test(dataProvider = "csvData")
    public void loginTest(String username,
                          String password,
                          boolean expectedResult) {

        System.out.println("Username: " + username);

        System.out.println("Password: " + password);

        System.out.println("Expected: " + expectedResult);

        System.out.println("--------------------");
    }
}