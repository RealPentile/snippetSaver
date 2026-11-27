/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainPackage;

import java.util.*;

/**
 *
 * @author aalek
 */
public class Snippet implements SnippetInterface{

    
    private int id;
    private String title="";
    private String text="";
    private List<String> tag;

    public Snippet(int id,String title,String text,List<String> tag) {
        this.title=title;
        this.text=text;
        this.tag = tag;
        this.id=id;
    }

    
    
    
    
    @Override
    public String toString(){
        String temp="";
        for(int i=0;i<tag.size();i++){
            temp+=tag.get(i);
            if(i<tag.size()-1){                                                                 //output for the list on the screen
                temp+=",";
            }
        }
        return String.format("                  %s%nNumber:%d%nTags:%s%n%n%s%n%n%n%n",title,id,temp,text);
    }
    
    
    @Override
    public void editTitle(String title) throws Exception{
        if(title.equals(""))throw new Exception("Title can't be empty string");                
        System.out.printf("Title changed from \"%s\" to \"%s\"",this.title,title);
        this.title=title;
    }

    @Override
    public void editText(String text) throws Exception{
        if(text.equals(""))throw new Exception("Text can't be empty string");                   
        System.out.printf("Text changed from \"%s\" to \"%s\"",this.text,text);
        this.text=text;
    }
    
    @Override
    public void editTags(List<String> tag){                                                    
        this.tag=tag;
    }

    public String getTitle() {
        return title;
    }

    public String getText() {
        return text;
    }

    public List<String> getTag() {
        return tag;
    }

    public int getId() {
        return id;
    }
    
    
}
