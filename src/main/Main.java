package main;

import java.io.File;

import org.apache.commons.cli.*;

public class Main {
	
	public static void main(String[] args) throws ParseException {
		
		// создание опции 
 		Options options = new Options();
 		
 		// добавление опции "-o" для указания пути
 		Option outputOption = new Option("o", "output", true, "output path for results");
 		outputOption.setArgName("path");
 		options.addOption(outputOption);

 		// добавление опции "-p" для указания префика
 		Option prefixOption = new Option("p", "prefix", true, "prefix for output files");
 		prefixOption.setArgName("prefix");
 		options.addOption(prefixOption);	
 				
 		
 		// добавление опции "-a" для режима добавления
 		options.addOption("a", false, "adding to file");
 	 		 		
 		// добавление опции "-s" для вывода краткой статистики
 		options.addOption("s", false, "short statistics");

 		// добавление опции "-f" для вывода полной статистики
 		options.addOption("f", false, "full statistics");

 		//парсинг аргументов командной строки
 		CommandLineParser parser = new DefaultParser();
 		CommandLine cmd = parser.parse( options, args);
 		
 		// Получаем значения опций -o и -p (если заданы)
        String outputPath = cmd.hasOption("o") ? cmd.getOptionValue("o") : ".";
        String prefix = cmd.hasOption("p") ? cmd.getOptionValue("p") : "";
 		
 		// Получаем имена файлов из оставшихся аргументов
        String[] fileReading = cmd.getArgs();
        if (fileReading.length == 0) {
            System.out.println("Ошибка: Не указаны файлы для обработки или отсутствует обязательный аргумент после опции");
            System.exit(1);
        }
                    
        //Выполняем ЧТЕНИЕ данных в переменную
        String fileContent = FileProcessor.fileProcessor (fileReading);
      		
        //Выполняем СОРТИРОВКУ данных
        DataFilter.dataFilter(fileContent);
        
        // Создаем директорию, если она не существует
        File outputDir = new File(outputPath);
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }
              
        // Указываем директорию и префикс
        String integersFile = new File(outputDir, prefix + "integers.txt").getAbsolutePath();
        String floatsFile = new File(outputDir, prefix + "floats.txt").getAbsolutePath();
        String stringsFile = new File(outputDir, prefix + "strings.txt").getAbsolutePath();
        
        // Выполняем операции записи/дополнения
        // Режим ДОБАВЛЕНИЯ данных
        if (cmd.hasOption("a")) { 
            // Запись целых + статистика
            DataFilter.fileApp(DataFilter.allIntegers, integersFile);
            if (cmd.hasOption("f")) { 
            	Statistics.fullStatInt(DataFilter.allIntegers);
        	} else if (cmd.hasOption("s")) {
        		Statistics.shortStat(DataFilter.allIntegers);
        	}   
            // Запись вещественных + статистика
            DataFilter.fileApp(DataFilter.allFloats, floatsFile);
            if (cmd.hasOption("f")) { 
            	Statistics.fullStatFloats(DataFilter.allFloats);
        	} else if (cmd.hasOption("s")) {
        		Statistics.shortStat(DataFilter.allFloats);
        	}   
            // Запись строк + статистика
            DataFilter.fileApp(DataFilter.allStrings, stringsFile);
            if (cmd.hasOption("f")) { 
            	Statistics.fullStatStrings(DataFilter.allStrings);
        	} else if (cmd.hasOption("s")) {
        		Statistics.shortStat(DataFilter.allStrings);
        	}
        		
        // Режим ЗАПИСИ данных (по умолчанию)
        } else {
        	// Запись целых + статистика
        	DataFilter.fileWrite(DataFilter.allIntegers, integersFile);
            if (cmd.hasOption("f")) { 
            	Statistics.fullStatInt(DataFilter.allIntegers);
        	} else if (cmd.hasOption("s")) {
        		Statistics.shortStat(DataFilter.allIntegers);
        	}   
            // Запись вещественных + статистика
            DataFilter.fileWrite(DataFilter.allFloats, floatsFile);
            if (cmd.hasOption("f")) { 
            	Statistics.fullStatFloats(DataFilter.allFloats);
        	} else if (cmd.hasOption("s")) {
        		Statistics.shortStat(DataFilter.allFloats);
        	}    
            // Запись строк + статистика
            DataFilter.fileWrite(DataFilter.allStrings, stringsFile);
            if (cmd.hasOption("f")) { 
            	Statistics.fullStatStrings(DataFilter.allStrings);
        	} else if (cmd.hasOption("s")) {
        		Statistics.shortStat(DataFilter.allStrings);
        	}
        	
        }
	}
        
}
