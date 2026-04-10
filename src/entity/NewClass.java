package entity;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class NewClass {
    public static void main(String[] args) {
        String desktop = System.getProperty("user.home") 
                + FileSystems.getDefault().getSeparator() + "Desktop";

        Path raiz = Paths.get(desktop, "Libros");

        List<Book> libros = Arrays.asList(
            new Book("Génesis", "Gn.", 50),
            new Book("Éxodo", "Ex.", 40),
            new Book("Levítico", "Lev.", 27),
            new Book("Números", "Nm.", 36),
            new Book("Deuteronomio", "Dt.", 34),
            new Book("Josué", "Jos.", 24),
            new Book("Jueces", "Jue.", 21),
            new Book("Rut", "Rut.", 4),
            new Book("1 Samuel", "1 S.", 31),
            new Book("2 Samuel", "2 S.", 24),
            new Book("1 Reyes", "1 R.", 22),
            new Book("2 Reyes", "2 R.", 25),
            new Book("1 Crónicas", "1 Cr.", 29),
            new Book("2 Crónicas", "2 Cr.", 36),
            new Book("Esdras", "Esd.", 10),
            new Book("Nehemías", "Ne.", 13),
            new Book("Ester", "Est.", 10),
            new Book("Job", "Job.", 42),
            new Book("Salmos", "Sal.", 150),
            new Book("Proverbios", "Prov.", 31),
            new Book("Eclesiastés", "Ecl.", 12),
            new Book("Cantares", "Cant.", 8),
            new Book("Isaías", "Is.", 66),
            new Book("Jeremías", "Jer.", 52),
            new Book("Lamentaciones", "Lam.", 5),
            new Book("Ezequiel", "Ez.", 48),
            new Book("Daniel", "Dan.", 12),
            new Book("Oseas", "Os.", 14),
            new Book("Joel", "Joel.", 3),
            new Book("Amós", "Am.", 9),
            new Book("Abdías", "Abd.", 1),
            new Book("Jonás", "Jon.", 4),
            new Book("Miqueas", "Miq.", 7),
            new Book("Nahúm", "Nah.", 3),
            new Book("Habacuc", "Hab.", 3),
            new Book("Sofonías", "Sof.", 3),
            new Book("Hageo", "Ag.", 2),
            new Book("Zacarías", "Zac.", 14),
            new Book("Malaquías", "Mal.", 4),
            new Book("Mateo", "Mt.", 28),
            new Book("Marcos", "Mc.", 16),
            new Book("Lucas", "Lc.", 24),
            new Book("Juan", "Jn.", 21),
            new Book("Hechos", "Hch.", 28),
            new Book("Romanos", "Rm.", 16),
            new Book("1 Corintios", "1 Co.", 16),
            new Book("2 Corintios", "2 Co.", 13),
            new Book("Gálatas", "Gál.", 6),
            new Book("Efesios", "Ef.", 6),
            new Book("Filipenses", "Flp.", 4),
            new Book("Colosenses", "Col.", 4),
            new Book("1 Tesalonicenses", "1 Ts.", 5),
            new Book("2 Tesalonicenses", "2 Ts.", 3),
            new Book("1 Timoteo", "1 Tim.", 6),
            new Book("2 Timoteo", "2 Tim.", 4),
            new Book("Tito", "Tit.", 3),
            new Book("Filemón", "Flm.", 1),
            new Book("Hebreos", "Heb.", 13),
            new Book("Santiago", "Sant.", 5),
            new Book("1 Pedro", "1 Pe.", 5),
            new Book("2 Pedro", "2 Pe.", 3),
            new Book("1 Juan", "1 Jn.", 5),
            new Book("2 Juan", "2 Jn.", 1),
            new Book("3 Juan", "3 Jn.", 1),
            new Book("Judas", "Jud.", 1),
            new Book("Apocalipsis", "Ap.", 22)
        );

        try {
            Files.createDirectories(raiz);

            int index = 1;
            for (Book b : libros) {
                String fileName = String.format("(%d) %s.md", index++, b.name);
                Path archivo = raiz.resolve(fileName);

                if (!Files.exists(archivo)) {
                    List<String> lineas = new ArrayList<>();
                    lineas.add("## Capitulos de " + b.name);
                    lineas.add("");

                    for (int c = 1; c <= b.chapters; c++) {
                        lineas.add(String.format("- [[%s Cap%d]]", b.abbr, c));
                    }

                    Files.write(
                        archivo,
                        lineas,
                        StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE_NEW
                    );
                }
            }

            System.out.println("Carpeta 'Libros' creada en el Escritorio.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static class Book {
        final String name;
        final String abbr;
        final int chapters;
        Book(String name, String abbr, int chapters) {
            this.name = name;
            this.abbr = abbr;
            this.chapters = chapters;
        }
    }
}

