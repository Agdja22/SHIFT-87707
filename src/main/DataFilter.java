package main;


import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataFilter {
	
	// Объявляем статическе переменные для добавления элементов
	public static List<String> allIntegers = new ArrayList<>();
	public static List<String> allFloats = new ArrayList<>();
	public static List<String> allStrings = new ArrayList<>();
			
	// создаем метод для СОРТИРОВКИ содержимого
	public static void dataFilter(String text) {		
			
		// Разделяем содержимое файла по переводу строки
		String[] tokens = text.split("\\n");
			
		// Обрабатываем каждый токен
		for (String token : tokens) {
			// Очищаем токен от пробелов в начале и конце
			String cleanedToken = token.trim();
		            
			// Пропускаем пустые строки
			if (cleanedToken.isEmpty()) {
				continue;
			}
		        	
			try {
				// Пытаемся преобразовать в целое число
				Long.parseLong(cleanedToken);
				allIntegers.add(cleanedToken);
			} catch (NumberFormatException e) {
				try {
					// Пытаемся преобразовать в вещественное число
					Float.parseFloat(cleanedToken);
					allFloats.add(cleanedToken);
				} catch (NumberFormatException ex) {
					// Если не удалось, сохраняем как строку
					allStrings.add(cleanedToken);
				}
			}
		}
	}
				        
	// создаем метод для ЗАПИСИ файлов
	public static void fileWrite(List<String> lines, String filePath) {
		// Не создаем файл если список пуст
		if (lines == null || lines.isEmpty()) {
			return; 
	    }
		        
		//запись в файл с переводом строк
		try(FileWriter writer = new FileWriter(filePath, false)) {
			for (String line : lines) {
				writer.write(line + System.lineSeparator()); 	        
			}
	        writer.flush();
	        System.out.printf("Файл %s записан.\n", filePath);
		} catch (IOException ex) {
			System.out.println(ex.getMessage());
		}
	}
		
	// создаем метод для ДОБАВЛЕНИЯ данных в файлы
	public static void fileApp(List<String> lines, String filePath) {
		// Не создаем файл если список пуст
		if (lines == null || lines.isEmpty()) {
			return;
		}
		
		// добавление в файл
		try(FileWriter writer = new FileWriter(filePath, true))
			{
			for (String line : lines) {
				writer.write(line + System.lineSeparator()); 	        
			}
			writer.flush();        
			System.out.printf("файл %s дополнен.\n", filePath);
		}
		catch(IOException ex){
			System.out.println(ex.getMessage());
		}
	} 	
}
				
		