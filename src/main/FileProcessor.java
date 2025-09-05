package main;

import java.io.*;

public class FileProcessor {
	     
    // создаем метод для ЧТЕНИЯ фалов
 	public static String fileProcessor (String[] args) {
 			  
    // Создаем StringBuilder для накопления содержимого
    StringBuilder content = new StringBuilder();
    
    // Обрабатываем переданные файлы
    for (int i = 0; i < args.length; i++) {	
        String filename = args[i];
        
        try (FileReader reader = new FileReader(filename)) {
        	int c;
            while((c=reader.read())!=-1){
            	 content.append((char) c);
            }
            // Добавляем перевод строки между файлами (кроме последнего)
            if (i < args.length - 1) {
            	content.append("\n");	
            }           
        } catch(IOException ex){
            System.out.println(ex.getMessage());
        }   
    } 
    // Возвращаем результат в виде строки
    return content.toString();
              
    }
}