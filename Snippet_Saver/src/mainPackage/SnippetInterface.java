/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mainPackage;

import java.util.*;

/**
 *
 * @author aalek
 */
public interface SnippetInterface {
    
    void editTitle(String title)throws Exception;                   //simple interface in case i decide to add other kinds of snippets
    void editText(String text)throws Exception;
    public void editTags(List<String> tag);
    String toString();
}
