public class Cancion implements Multimedia{
    private String titulo, artista;

    public Cancion(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
    }

    public Cancion(){
        titulo = "Unknown";
        artista = "Unknown";
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    @Override
    public void grabar() {
        System.out.println("Grabando nueva cancion");
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo cancion " + titulo);
    }
}
