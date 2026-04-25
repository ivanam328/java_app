/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.List;
import model.Knjiga;
import model.Zanr;
import model.autor;

/**
 *
 * @author PC
 */
public class Contoller {
   private List<Knjiga> listaKnjiga;
   private List<autor> listaAutora;
   
   
   private static Contoller instance;
   public static Contoller getInstance(){
       if(instance==null){
           instance=new Contoller();
           }
       return instance;
  }

    private  Contoller() {
        autor autor1=new autor("Ivo","Andrić",1892,"Biografija");
        autor autor2=new autor("Meša","Selimović",1992,"rodjen u bih");
        autor autor3=new autor("Danilo","Kiš",1972,"Biografija danila kisa");
        
        
        Knjiga knjiga1=new Knjiga("Na drini cuprija",autor1,"73888282",1928,Zanr.ISTORIJISKI);
        Knjiga knjiga2=new Knjiga("Dervis i smrt",autor2,"873388383",1829,Zanr.ROMAN);
        Knjiga knjiga3=new Knjiga("Bašta, pepeo",autor3,"878383",1987,Zanr.POEZIJA);
        
        listaKnjiga=new ArrayList<>();
        listaAutora=new ArrayList<>();
        
        listaAutora.add(autor1);
        listaAutora.add(autor2);
        listaAutora.add(autor3);
        
        listaKnjiga.add(knjiga1);
        listaKnjiga.add(knjiga2);
        listaKnjiga.add(knjiga3);

    }

    public List<Knjiga> getListaKnjiga() {
        return listaKnjiga;
    }

    public void setListaKnjiga(List<Knjiga> listaKnjiga) {
        this.listaKnjiga = listaKnjiga;
    }

    public List<autor> getListaAutora() {
        return listaAutora;
    }

    public void setListaAutora(List<autor> listaAutora) {
        this.listaAutora = listaAutora;
    }

    public void obrisiKnjigu(int selektovaniRed) {
listaKnjiga.remove(selektovaniRed);
    }

    public void dodajKnjigu(Knjiga novaKnjiga) {
        listaKnjiga.add(novaKnjiga);
    }
   
   
} 




