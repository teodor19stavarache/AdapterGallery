#  MultiGallery — Design Pattern: Adapter

O aplicație Java Swing care demonstrează **Design Pattern-ul Adapter** printr-o galerie multimedia interactivă, capabilă să afișeze și să gestioneze tipuri diverse de fișiere: imagini, PDF-uri, documente Word, tabele Excel și clipuri video.

---

##  Design Pattern: Adapter

### Problema
Fiecare tip de fișier (imagine, PDF, Word, Excel, video) are propria sa bibliotecă și API incompatibil cu restul. Aplicația nu poate trata toate fișierele uniform.

### Soluția — Adapter
Interfața comună `MediaFile` definește contractul:
```
openFile()      → deschide fișierul în aplicația nativă
getFileName()   → returnează numele fișierului
getThumbnail()  → generează previzualizare ImageIcon
```

Fiecare **Adapter** traduce API-ul specific al bibliotecii sale la această interfață:

```
MediaFile (interface)
│
├── ImageAdapter  ──→  RealImageLoader    (javax.imageio)
├── PDFAdapter    ──→  AdvancedPDFEngine  (Apache PDFBox)
├── WordAdapter   ──→  WordProcessorEngine (Apache POI XWPF)
├── ExcelAdapter  ──→  ExcelSpreadsheetEngine (Apache POI XSSF)
└── VideoAdapter  ──→  VideoCodecEngine   (JCodec)
```

---

##  Structura Proiectului

```
AdapterGallery/
├── src/
│   └── Main/
│       ├── MediaFile.java        # Interfața Target (contractul comun)
│       ├── Adaptees.java         # Clasele Adaptee (motoarele specifice)
│       ├── MediaAdapters.java    # Adapter-ele pentru fiecare tip
│       ├── GalleryGUI.java       # Interfața grafică Swing
│       └── Main.java             # Punct de intrare
├── libs/                         # Biblioteci externe (.jar)
│   ├── pdfbox-3_0_6.jar
│   ├── poi-5_2_3.jar
│   ├── poi-ooxml-5_2_3.jar
│   ├── jcodec-0_2_5.jar
│   └── ... (alte dependențe)
├── media/                        # Fișiere de test (adaugă propriile fișiere)
│   ├── imagini/
│   ├── video/
│   └── documente/
├── run.bat                       # Script rulare Windows
├── run.sh                        # Script rulare Linux/Mac
└── README.md
```

---

##  Cum Rulezi Proiectul

### Cerințe
- **Java JDK 11+** — [Download](https://adoptium.net/)
- Toate fișierele `.jar` din folderul `libs/` trebuie să fie prezente

### Windows
```bat
run.bat
```

### Linux / macOS
```bash
chmod +x run.sh
./run.sh
```

### Manual (orice OS)
```bash
# Compilare
javac -cp "libs/*" -d out src/Main/*.java

# Rulare
java -cp "out:libs/*" Main.Main       # Linux/Mac
java -cp "out;libs/*" Main.Main       # Windows
```

---

##  Funcționalități

| Funcționalitate | Detalii |
|---|---|
|  **Adaugă fișiere** | Buton + FileChooser cu selecție multiplă |
|  **Căutare live** | Filtrare după nume în timp real |
|  **Categorii** | Filtrare pe tip: Imagini, PDF, Word, Excel, Video |
|  **Preview automat** | Thumbnail generat automat pentru fiecare tip |
|  **Deschidere nativă** | Click pe card deschide fișierul în aplicația default |
|  **UI Modern** | Design Royal Blue cu gradient, carduri rotunjite |

### Preview-uri generate automat:
- **Imagini** — miniatură scaled la 180×160px
- **PDF** — render pagina 1 la 72 DPI
- **Word** — extrage și afișează primele paragrafe pe "foaie virtuală"
- **Excel** — desenează tabelul cu primele 6 rânduri și 3 coloane
- **Video** — captează cadrul 1 cu simbol ▶ suprapus

---

##  Biblioteci Utilizate

| Bibliotecă | Versiune | Scop |
|---|---|---|
| Apache PDFBox | 3.0.6 | Render PDF → imagine |
| Apache POI | 5.2.3 | Citire Word (.docx) și Excel (.xlsx) |
| JCodec | 0.2.5 | Extragere cadru din video (.mp4) |
| Commons Collections | 4.4 | Dependență POI |
| Commons Compress | 1.26.0 | Dependență POI |
| Commons IO | 2.15.1 | Dependență PDFBox |
| FontBox | 3.0.6 | Dependență PDFBox |

---

##  Autor

Proiect realizat pentru demonstrarea **Design Pattern-ului Adapter** în Java.
