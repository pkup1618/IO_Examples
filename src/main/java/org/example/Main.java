package org.example;


import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.Objects;

public class Main {
    public static void main(String[] args) throws IOException {
        String projectPath = System.getProperty("user.dir");

//        read("/");

//        read(projectPath);

        getDiskStats(new File("/"));
        getFileStats(new File("C:\\Users\\andrey\\ideaProjects\\IO Examples\\src\\main\\resources\\in.txt"));
    }

    // With "/" root of C disk
    public static void read(String filePath) {
        File file = new File(filePath);

        if (file.exists()) {
            String[] fileNames = Objects.requireNonNull(file.list());

            for (String subfile : fileNames) {
                System.out.println(subfile);
            }
        }
    }


    public static void getDiskStats(File file) {
        if (!file.exists()) {
            System.out.println("Файл не найден: " + file.getPath());
            return;
        }

        try {
            System.out.println("=== Статистика файла ===");
            System.out.println("Имя файла:          " + file.getName());
            System.out.println("Путь (getPath):     " + file.getPath());
            System.out.println("Абсолютный путь:    " + file.getAbsolutePath());

            // Тот самый "чистый" путь
            System.out.println("Канонический путь:  " + file.getCanonicalPath());

            long totalSpaceB = file.getTotalSpace();
            long freeSpaceB = file.getFreeSpace();
            long usableSpaceB = file.getUsableSpace();

            System.out.println("--- Место на диске ---");
            System.out.println("Всего на разделе:   " + totalSpaceB + " Bytes");
            System.out.println("Физически свободно: " + freeSpaceB + " Bytes");
            System.out.println("Доступно юзеру:     " + usableSpaceB + " Bytes");

            long totalSpaceKB = file.getTotalSpace() / 1024;
            long freeSpaceKB = file.getFreeSpace() / 1024;
            long usableSpaceKB = file.getUsableSpace() / 1024;

            System.out.println("--- Место на диске ---");
            System.out.println("Всего на разделе:   " + totalSpaceKB + " KB");
            System.out.println("Физически свободно: " + freeSpaceKB + " KB");
            System.out.println("Доступно юзеру:     " + usableSpaceKB + " KB");

            long totalSpaceMB = file.getTotalSpace() / 1024 / 1024;
            long freeSpaceMB = file.getFreeSpace() / 1024 / 1024;
            long usableSpaceMB = file.getUsableSpace() / 1024 / 1024;

            System.out.println("--- Место на диске ---");
            System.out.println("Всего на разделе:   " + totalSpaceMB + " MB");
            System.out.println("Физически свободно: " + freeSpaceMB + " MB");
            System.out.println("Доступно юзеру:     " + usableSpaceMB + " MB");
            System.out.println("=======================");

            long totalSpaceGB = file.getTotalSpace() / 1024 / 1024 / 1024;
            long freeSpaceGB = file.getFreeSpace() / 1024 / 1024 / 1024;
            long usableSpaceGB = file.getUsableSpace() / 1024 / 1024 / 1024;

            System.out.println("--- Место на диске ---");
            System.out.println("Всего на разделе:   " + totalSpaceGB + " GB");
            System.out.println("Физически свободно: " + freeSpaceGB + " GB");
            System.out.println("Доступно юзеру:     " + usableSpaceGB + " GB");
            System.out.println("=======================");

        } catch (IOException e) {
            System.err.println("Ошибка при получении канонического пути: " + e.getMessage());
        }
    }


    public static void getFileStats(File file) throws IOException {
        if (!file.exists()) {
            System.out.println("Объект по пути '" + file.getPath() + "' не существует.");
            return;
        }

        System.out.println("=== Свойства объекта ===");
        System.out.println("Имя:                " + file.getName());
        System.out.println("Тип:                " + (file.isDirectory() ? "Папка" : "Файл"));

        System.out.println("=== Пути ===");
        System.out.println("Путь (getPath):     " + file.getPath());
        System.out.println("Абсолютный путь:    " + file.getAbsolutePath());
        System.out.println("Canonical путь:     " + file.getCanonicalPath());


        // Размер конкретного файла
        long bytes = file.length();
        System.out.printf("Размер:         %,d байт (%.2f КБ)%n", bytes, bytes / 1024.0);

        System.out.println("--- Права доступа ---");
        System.out.println("Чтение:         " + (file.canRead() ? "Да" : "Нет"));
        System.out.println("Запись:         " + (file.canWrite() ? "Да" : "Нет"));
        System.out.println("Выполнение:     " + (file.canExecute() ? "Да" : "Нет"));

        // Время последнего изменения
        long lastModified = file.lastModified();
        System.out.println("Изменен:        " + new Date(lastModified));

        System.out.println("Скрытый:        " + (file.isHidden() ? "Да" : "Нет"));
        System.out.println("========================");
    }

}