package Main;

public class Main {
    public static void main(String[] args) {
        // SwingUtilities.invokeLater asigura ca GUI-ul porneste pe Event Dispatch Thread (buna practica Swing)
        javax.swing.SwingUtilities.invokeLater(() -> {
            GalleryGUI gui = new GalleryGUI();

            // -------------------------------------------------------
            // DEMO: decomentează liniile de mai jos dacă vrei fișiere
            // preîncărcate la pornire. Asigură-te că fișierele există
            // la căile respective față de directorul de rulare.
            // -------------------------------------------------------
            // gui.addMedia(new ImageAdapter("media/imagini/foto1.png"));
            // gui.addMedia(new ImageAdapter("media/imagini/foto2.jpg"));
            // gui.addMedia(new VideoAdapter("media/video/demo.mp4"));
            // gui.addMedia(new WordAdapter("media/documente/referat.docx"));
            // gui.addMedia(new ExcelAdapter("media/documente/orar.xlsx"));
            // gui.addMedia(new PDFAdapter("media/documente/curs.pdf"));

            System.out.println("✅ Aplicatia MultiGallery a pornit cu succes.");
            System.out.println("📂 Foloseste butonul 'Adauga Fisier' pentru a incarca fisiere.");
        });
    }
}