package main;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Statistics {
	// создаем метод для сбора КРАТКОЙ СТАТистики 
	public static void shortStat(List<String> lines) {
		// не выполняем, если переменная пустая 
		if (lines == null || lines.isEmpty()) {
			return;
		}
		System.out.println("	Краткая статистика по операции:");
		System.out.printf("Количество записанных элементов: %d \n\n", lines.size());
	}
		
	// создаем метод для сбора ПОЛНОЙ СТАТистики (целые числа)
	public static void fullStatInt (List<String> lines) {
		// не выполняем, если переменная пустая 
		if (lines == null || lines.isEmpty()) {
			return;
		}
		try {
			// Преобразуем ArrayList в массив long
			long[] numbersArray = lines.stream()
					.mapToLong(Long::parseLong)
					.toArray();
		            
			// Вычисляем статистику с помощью Stream API
			long min = Arrays.stream(numbersArray).min().orElse(0);
			long max = Arrays.stream(numbersArray).max().orElse(0);
			long sum = Arrays.stream(numbersArray).sum();
			double average = Arrays.stream(numbersArray).average().orElse(0.0);
		            
			// Выводим результаты
			System.out.println("	Статистика по операции");
			System.out.printf("Количество записанных элементов: %d \n", lines.size());
			System.out.println("Минимальное записанное значение: " + min);
			System.out.println("Максимальное записанное значение: " + max);
			System.out.println("Среднее арифметическое значение: " + average);
			System.out.println("Сумма записанных элементов: " + sum);
			System.out.println("");
		                         
		} catch (NumberFormatException e) {
			System.out.println("Ошибка преобразования строки" + e.getMessage());
		}	
	}
		
	// создаем метод для сбора ПОЛНОЙ СТАТистики(вещественные числа)
	public static void fullStatFloats (List<String> lines) {
		// не выполняем, если переменная пустая 
		if (lines == null || lines.isEmpty()) {
			return;
		}
				
		try {
			// Преобразуем ArrayList в массив double
			double[] numbersArray = lines.stream()
				.mapToDouble(Double::parseDouble)
				.toArray();
	    
			// Вычисляем статистику с помощью Stream API
			double min = Arrays.stream(numbersArray).min().orElse(0.0);
			double max = Arrays.stream(numbersArray).max().orElse(0.0);
			double sum = Arrays.stream(numbersArray).sum();
			double average = Arrays.stream(numbersArray).average().orElse(0.0);
	    
			// Выводим результаты
			System.out.println("	Статистика по операции");
			System.out.printf("Количество записанных элементов: %d \n", lines.size());
			System.out.println("Минимальное записанное значение: " + min);
			System.out.println("Максимальное записанное значение: " + max);
			System.out.println("Среднее арифметическое значение: " + average);
			System.out.println("Сумма записанных элементов: " + sum);
			System.out.println("");
				
		} catch (NumberFormatException e) {
			System.out.println("Ошибка преобразования строки" + e.getMessage());
		}
	}
		
	// создаем метод для сбора ПОЛНОЙ СТАТистики(строки)
	public static void fullStatStrings (List<String> lines) {
		// не выполняем, если переменная пустая 
		if (lines == null || lines.isEmpty()) {
			return;
		}
				
		try {		
			// Вычисляем статистику с помощью Stream API
			Optional<String> shortest = lines.stream()
					.min(Comparator.comparingInt(String::length));  
			Optional<String> longest = lines.stream()
					.max(Comparator.comparingInt(String::length));
		
			// Выводим результаты
			System.out.println("	Статистика по операции");
			System.out.printf("Количество записанных элементов: %d \n", lines.size());
			System.out.println("Самая короткая строка: \"" + shortest.get() + "\", " + shortest.get().length() + " символа");
			System.out.println("Самая длинная строка: \"" + longest.get() + "\", " + longest.get().length() + " символа");         
			System.out.println("");
				
		} catch (NumberFormatException e) {
			System.out.println("Ошибка при обработке строк: " + e.getMessage());
		}
	}
}
