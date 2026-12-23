package Musica.principal;

import Musica.modelos.MinhasPreferidas;
import Musica.modelos.Musica;
import Musica.modelos.Podcast;

public class Principal{
    public static void main(String[] args){
        Musica minhaMusica = new Musica();
        minhaMusica.setTitulo(" Azul ");
        minhaMusica.setCantor(" Gal Costa ");

        for(int i = 0 ; i < 1000; i++){
            minhaMusica.reproduz();
        }
        for(int i = 0; i < 50; i++){
            minhaMusica.curte();
        }
        Podcast meuPodcast = new Podcast();
        meuPodcast.setTitulo("Flow podcast");
        meuPodcast.setApresentador("igor");

        for(int i = 0 ; i < 5000; i++){
            meuPodcast.reproduz();
        }
        for(int i = 0 ; i < 1000; i++){
            meuPodcast.curte();
        }
        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.inclui(meuPodcast);
        preferidas.inclui(minhaMusica);
    }
}
