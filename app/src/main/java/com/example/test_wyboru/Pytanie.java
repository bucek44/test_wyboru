package com.example.test_wyboru;

public class Pytanie {
    private String trescPytania;
    private  String[] odpowiedzi;
    private  int poprawnaOdpowiedz;
    private boolean czyPoprawnieOdpowiedziano;

    public Pytanie(String trescPytania,
                   String odpA,String odpB,String odpC,String odpD, int poprawnaOdpowiedz) {

        this.trescPytania = trescPytania;
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
        odpowiedzi = new String[]{
                odpA,
                odpB,
                odpC,
                odpD
        };
    }
}
