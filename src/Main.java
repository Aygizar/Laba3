import java.sql.*;
import java.util.Scanner;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner scan = new Scanner(System.in);
        lab1 a = new lab1();
        a.sozd();
        while(true) {
            System.out.println("Выберите действие");
            System.out.println("1.Вывести все таблицы");
            System.out.println("2.Создать таблицу");
            System.out.println("3.Ввести две матрицы с клавиатуры и каждую из них сохранить");
            System.out.println("4.Перемножить, сложить, вычесть, возвести в степень матрицы, а также сохранить");
            System.out.println("5.Сохранить результаты из PostgreSQL в Excel и вывести их в консоль");
            System.out.println("0.Завершение работы");
            int vib = scan.nextInt();
            if(vib == 0) break;
            if(vib == 1) a.tabl();
            if(vib == 2) a.sozdt();
            if(vib == 3) a.vvod();
            if(vib == 4) a.operacii();
            if(vib == 5) a.exel();
        }
    }
}

// базовый класс - хранит матрицы
class ArrayPI {
    double[][] matA = new double[7][7];
    double[][] matB = new double[7][7];
    boolean entered = false;

    void printMatrix(double[][] m, String name) {
        System.out.println("Матрица " + name + ":");
        for(int i = 0; i < 7; i++) {
            for(int j = 0; j < 7; j++) System.out.printf("%10.2f", m[i][j]);
            System.out.println();
        }
        System.out.println();
    }
}

// наследник - умножение матриц
final class Multiply extends ArrayPI {
    double[][] run(double[][] a, double[][] b) {
        double[][] res = new double[7][7];
        for(int i = 0; i < 7; i++)
            for(int j = 0; j < 7; j++)
                for(int k = 0; k < 7; k++)
                    res[i][j] += a[i][k] * b[k][j];
        return res;
    }
}

// наследник - сложение матриц
final class Add extends ArrayPI {
    double[][] run(double[][] a, double[][] b) {
        double[][] res = new double[7][7];
        for(int i = 0; i < 7; i++)
            for(int j = 0; j < 7; j++)
                res[i][j] = a[i][j] + b[i][j];
        return res;
    }
}

// наследник - вычитание матриц
final class Sub extends ArrayPI {
    double[][] run(double[][] a, double[][] b) {
        double[][] res = new double[7][7];
        for(int i = 0; i < 7; i++)
            for(int j = 0; j < 7; j++)
                res[i][j] = a[i][j] - b[i][j];
        return res;
    }
}

// наследник - возведение матрицы в степень
final class Power extends ArrayPI {
    double[][] run(double[][] a, int deg) {
        double[][] res = new double[7][7];
        for(int i = 0; i < 7; i++) res[i][i] = 1; // единичная матрица
        Multiply mul = new Multiply();
        for(int d = 0; d < deg; d++) res = mul.run(res, a);
        return res;
    }
}

class lab1 extends ArrayPI {
    Connection conn;
    Statement stat;
    Scanner scan = new Scanner(System.in);

    void sozd() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        try {
            conn = DriverManager.getConnection(url, "postgres", "pur");
            System.out.println("Подключение прошло успешно");
        } catch(SQLException e) {
            System.out.println("Не удалось подключиться к базе данных");
            System.out.println(e);
        }
        stat = conn.createStatement();
    }

    void saveMatrix(double[][] m, String name) throws SQLException {
        stat.executeUpdate("DELETE FROM matrices WHERE matrix_name = '" + name + "'");
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO matrices(matrix_name,row_num,col_num,value) VALUES(?,?,?,?)");
        for(int i = 0; i < 7; i++) {
            for(int j = 0; j < 7; j++) {
                ps.setString(1, name); ps.setInt(2, i);
                ps.setInt(3, j); ps.setDouble(4, m[i][j]);
                ps.executeUpdate();
            }
        }
        ps.close();
    }

    void tabl() throws SQLException {
        ResultSet rs = stat.executeQuery("SELECT table_name FROM information_schema.tables " +
                "WHERE table_schema = 'public' AND table_type = 'BASE TABLE' ORDER BY table_name");
        System.out.println("\n=== Таблицы в базе данных ===");
        int n = 0;
        while(rs.next()) System.out.println(++n + ". " + rs.getString("table_name"));
        if(n == 0) System.out.println("Таблиц нет");
        rs.close();
    }

    void sozdt() throws SQLException {
        stat.executeUpdate("CREATE TABLE IF NOT EXISTS matrices (" +
                "id SERIAL PRIMARY KEY, " +
                "matrix_name VARCHAR(30), " +
                "row_num INT, " +
                "col_num INT, " +
                "value DOUBLE PRECISION)");
        System.out.println("Таблица matrices создана");
    }

    void vvod() throws SQLException {
        System.out.println("Вводим матрицу A (7x7):");
        for(int i = 0; i < 7; i++)
            for(int j = 0; j < 7; j++) {
                System.out.print("mA[" + i + "][" + j + "] = ");
                matA[i][j] = scan.nextDouble();
            }
        System.out.println("Вводим матрицу B (7x7):");
        for(int i = 0; i < 7; i++)
            for(int j = 0; j < 7; j++) {
                System.out.print("mB[" + i + "][" + j + "] = ");
                matB[i][j] = scan.nextDouble();
            }
        entered = true;
        printMatrix(matA, "A");
        printMatrix(matB, "B");
        saveMatrix(matA, "A");
        saveMatrix(matB, "B");
        System.out.println("Матрицы сохранены в БД");
    }

    void operacii() throws SQLException {
        if(!entered) { System.out.println("Сначала введите матрицы (пункт 3)"); return; }

        Multiply mul = new Multiply();
        double[][] res1 = mul.run(matA, matB);
        System.out.println("=== A * B ===");
        printMatrix(res1, "A*B");
        saveMatrix(res1, "A_mul_B");

        Add add = new Add();
        double[][] res2 = add.run(matA, matB);
        System.out.println("=== A + B ===");
        printMatrix(res2, "A+B");
        saveMatrix(res2, "A_add_B");

        Sub sub = new Sub();
        double[][] res3 = sub.run(matA, matB);
        System.out.println("=== A - B ===");
        printMatrix(res3, "A-B");
        saveMatrix(res3, "A_sub_B");

        System.out.print("Введите степень для матрицы A: ");
        int deg = scan.nextInt();
        Power pw = new Power();
        double[][] res4 = pw.run(matA, deg);
        System.out.println("=== A^" + deg + " ===");
        printMatrix(res4, "A^" + deg);
        saveMatrix(res4, "A_pow_" + deg);

        System.out.println("Все результаты сохранены в БД");
    }

    void exel() throws SQLException {
        ResultSet rs = stat.executeQuery(
                "SELECT * FROM matrices ORDER BY matrix_name, row_num, col_num");
        String path = System.getProperty("user.home") + "/Desktop/matrices.csv";
        System.out.println("\nДанные из БД:");
        try(FileOutputStream fos = new FileOutputStream(path);
            OutputStreamWriter fw = new OutputStreamWriter(fos, "UTF-8")) {
            fos.write(0xEF); fos.write(0xBB); fos.write(0xBF);
            fw.write("ID;Матрица;Строка;Столбец;Значение\n");
            while(rs.next()) {
                int id = rs.getInt("id");
                String mn = rs.getString("matrix_name");
                int r = rs.getInt("row_num");
                int c = rs.getInt("col_num");
                double v = rs.getDouble("value");
                System.out.println(id + " | " + mn + "[" + r + "][" + c + "] = " + v);
                fw.write(id + ";" + mn + ";" + r + ";" + c + ";" + v + "\n");
            }
            System.out.println("Файл сохранён: " + path);
        } catch(IOException e) {
            System.out.println("Ошибка файла: " + e.getMessage());
        }
        rs.close();
    }
}
