/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainPackage;

import java.io.*;
import java.util.*;

/**
 *
 * @author aalek
 */
public class ListManager {                                              //keeps the lists with different tags and all snippets
    private static int idCounter=0;
    
    public static int temp;
    
    private static List<Snippet> list = new ArrayList<>();
    private static List<String> tags = new ArrayList<>();
    
    public static void listAdd(Snippet snippet){
        ListManager.list.add(snippet);
    }
    
    public static void tagsAdd(String tag){
        ListManager.tags.add(tag);
    }
    
    public static List<Snippet> listGet(){
        return ListManager.list;
    }
    
    public static List<String> tagsGet(){
        return ListManager.tags;
    }
    
    
    public static void listEdit(String title,String text,List<String> tags) throws Exception{
        list.get(temp).editTitle(title);
        list.get(temp).editText(text);
        list.get(temp).editTags(tags);
    }
    
    public static void remove(){
        list.remove(temp);
    }
    
    public static void updateFile(){
        String save="";
        for(String a:tags){
            save+=String.format("%s%n", a);
        }
        File saveFile = new File("save.txt");
        save+=String.format("*@&$^!JSB*J!HS%n");
        for(Snippet a:list){
            save+=String.format("%s!#*$^@*%s!#*$^@*%d",a.getTitle(),a.getText(),a.getId());            //updates the information in the file
            for(String b:a.getTag()){
                save+=String.format("!#*$^@*%s",b);
            }
            save+=String.format("@****###&@@#%n");
        }
        try (FileWriter myWriter = new FileWriter("save.txt")) {
      myWriter.write(save);
      System.out.println("Successfully rewrote the file.");
    } catch (IOException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
    }

    public static int getIdCounter() {
        return idCounter;
    }

    public static void setIdCounter(int aIdCounter) {
        idCounter = aIdCounter;
    }
    
    
    
    
}
