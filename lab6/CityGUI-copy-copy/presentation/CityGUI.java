package presentation;
import domain.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

/**
 * La clase CityGUI representa la interfaz gráfica de la ciudad.
 * Es una ventana que muestra una cuadrícula representando la ciudad y un botón para avanzar el tiempo (tic-tac).
 * @version 1.1
 */
public class CityGUI extends JFrame{  
    public static final int SIDE=20;
    public final int SIZE;
    private JButton ticTacButton;
    private JPanel  controlPanel;
    private PhotoCity photo;
    private City theCity;
    
    /**
     * Constructor privado de CityGUI.
     * Inicializa la ciudad y los elementos de la interfaz gráfica.
     */
    private CityGUI() {
        theCity=new City();
        SIZE=theCity.getSize();
        prepareElementsMenu();
        prepareElements();
        prepareActions();
    }
    
    /**
     * Prepara los elementos de la interfaz gráfica.
     * Configura la ventana, el panel de la ciudad y el botón.
     */
    private void prepareElements() {
        setTitle("Schelling City");
        photo=new PhotoCity(this);
        ticTacButton=new JButton("Tic-tac");
        setLayout(new BorderLayout());
        add(photo,BorderLayout.NORTH);
        add(ticTacButton,BorderLayout.SOUTH);
        setSize(new Dimension(SIDE*SIZE+15,SIDE*SIZE+72)); 
        setResizable(false);
        photo.repaint();
    }
    
    /**
     * Prepara la barra de menú con las opciones básicas de entrada/salida.
     */
    private void prepareElementsMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem nuevo = new JMenuItem("Nuevo");
        JMenuItem abrir = new JMenuItem("Abrir");
        JMenuItem guardarComo = new JMenuItem("Guardar como");
        JMenuItem importar = new JMenuItem("Importar");
        JMenuItem exportar = new JMenuItem("Exportar como");
        JMenuItem salir = new JMenuItem("Salir");
        menuArchivo.add(nuevo);
        menuArchivo.addSeparator();
        menuArchivo.add(abrir);
        menuArchivo.add(guardarComo);
        menuArchivo.addSeparator();
        menuArchivo.add(importar);
        menuArchivo.add(exportar);
        menuArchivo.addSeparator();
        menuArchivo.add(salir);
        nuevo.addActionListener(e -> {
            theCity = new City();
            photo = new PhotoCity(this);
            getContentPane().removeAll();
            add(photo, BorderLayout.NORTH);
            add(ticTacButton, BorderLayout.SOUTH);
            revalidate();
            repaint();
        });
        abrir.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int resultado = chooser.showOpenDialog(this);
            if (resultado == JFileChooser.APPROVE_OPTION) {
                open00(chooser.getSelectedFile());
            }
        });
        guardarComo.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar ciudad");
            chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos .dat", "dat"));
            int resultado = chooser.showSaveDialog(this);
            if (resultado == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                if (!file.getName().toLowerCase().endsWith(".dat")) {
                    file = new File(file.getAbsolutePath() + ".dat");
                }
                save00(file);
            }
        });
                importar.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos de texto", "txt"));
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                import00(chooser.getSelectedFile());
            }
        });
        exportar.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos de texto", "txt"));
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                if (!file.getName().toLowerCase().endsWith(".txt")) {
                    file = new File(file.getAbsolutePath() + ".txt");
                }
                export00(file);
            }
        });
        salir.addActionListener(e -> System.exit(0));
        menuBar.add(menuArchivo);
        setJMenuBar(menuBar);
    }

    /**
     * Prepara las acciones de los elementos de la interfaz.
     * Configura el comportamiento del botón y el cierre de la ventana.
     */
    private void prepareActions(){
        setDefaultCloseOperation(EXIT_ON_CLOSE);       
        ticTacButton.addActionListener(
            new ActionListener(){
                public void actionPerformed(ActionEvent e) {
                    ticTacButtonAction();
                }
            });

    }

    /**
     * Acción que se ejecuta al hacer clic en el botón "Tic-tac".
     * Avanza el tiempo en la ciudad y redibuja el panel.
     */
    private void ticTacButtonAction() {
        theCity.ticTac();
        photo.repaint();
    }

    /**
     * Devuelve la instancia de la ciudad.
     * @return La ciudad que se está visualizando.
     */
    public City gettheCity(){
        return theCity;
    }
    
    private void save00(File file) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(theCity);
            JOptionPane.showMessageDialog(this, "Ciudad guardada exitosamente.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void open00(File file) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            theCity = (City) ois.readObject();
            photo = new PhotoCity(this);
            getContentPane().removeAll();
            add(photo, BorderLayout.NORTH);
            add(ticTacButton, BorderLayout.SOUTH);
            revalidate();
            repaint();
            JOptionPane.showMessageDialog(this, "Ciudad cargada exitosamente.");
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error al abrir: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void export00(File file) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (int r = 0; r < theCity.getSize(); r++) {
                for (int c = 0; c < theCity.getSize(); c++) {
                    Item item = theCity.getItem(r, c);
                    if (item != null) {
                        String tipo = item.getClass().getSimpleName();
                        char estado = (item instanceof Agent a) ? a.getState() : '-';
                        String color = "#" + Integer.toHexString(item.getColor().getRGB()).substring(2).toUpperCase();
                        pw.println(tipo + " " + r + " " + c + " " + estado + " " + color);
                    }
                }
            }
            JOptionPane.showMessageDialog(this, "Ciudad exportada exitosamente.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al exportar la ciudad.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void import00(File file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            theCity = new City();
            for (int r = 0; r < theCity.getSize(); r++) {
                for (int c = 0; c < theCity.getSize(); c++) {
                    theCity.removeItem(r, c);
                }
            }
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.trim().split("\\s+");
                if (partes.length < 5) continue;
                String tipo = partes[0];
                int fila = Integer.parseInt(partes[1]);
                int columna = Integer.parseInt(partes[2]);
                switch (tipo) {
                    case "Walker" -> new Walker(theCity, fila, columna);
                    case "Person" -> new Person(theCity, fila, columna);
                    case "Schelling" -> new Schelling(theCity, fila, columna);
                    case "TrafficLight" -> theCity.setItem(fila, columna, new TrafficLight());
                    case "Building" -> {
                        try {
                            new Building(theCity, fila, columna);
                        } catch (IllegalArgumentException ex) {
                            System.err.println("No se pudo colocar el edificio en (" + fila + ", " + columna + "): " + ex.getMessage());
                        }
                    }
                    case "Assassin" -> new Assassin(theCity, fila, columna);
                }
            }
            photo = new PhotoCity(this);
            getContentPane().removeAll();
            add(photo, BorderLayout.NORTH);
            add(ticTacButton, BorderLayout.SOUTH);
            revalidate();
            repaint();
            JOptionPane.showMessageDialog(this, "Ciudad fue importada.");
        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error al importar la ciudad.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    
    /**
     * Método principal para ejecutar la aplicación.
     * @param args Argumentos de la línea.
     */
    public static void main(String[] args) {
        CityGUI cg=new CityGUI();
        cg.setVisible(true);
    }  
}

/**
 * La clase PhotoCity representa el panel que dibuja la ciudad.
 * Extiende JPanel y se encarga de dibujar la cuadrícula y los elementos de la ciudad.
 */
class PhotoCity extends JPanel{
    private CityGUI gui;

    /**
     * Constructor de PhotoCity.
     * @param gui La ventana principal que contiene este panel.
     */
    public PhotoCity(CityGUI gui) {
        this.gui=gui;
        setBackground(Color.white);
        setPreferredSize(new Dimension(gui.SIDE*gui.SIZE+10, gui.SIDE*gui.SIZE+10));         
    }

    /**
     * Dibuja la ciudad en el panel.
     * @param g El objeto Graphics utilizado para dibujar.
     */
    public void paintComponent(Graphics g){
        City theCity=gui.gettheCity();
        super.paintComponent(g);
        for (int c=0;c<=theCity.getSize();c++){
            g.drawLine(c*gui.SIDE,0,c*gui.SIDE,theCity.getSize()*gui.SIDE);
        }
        for (int f=0;f<=theCity.getSize();f++){
            g.drawLine(0,f*gui.SIDE,theCity.getSize()*gui.SIDE,f*gui.SIDE);
        }       
        for (int f=0;f<theCity.getSize();f++){
            for(int c=0;c<theCity.getSize();c++){
                if (theCity.getItem(f,c)!=null){
                    g.setColor(theCity.getItem(f,c).getColor());
                    if (theCity.getItem(f,c).shape()==Item.SQUARE){                  
                        if (theCity.getItem(f,c).isActive()){
                            g.fillRoundRect(gui.SIDE*c+1,gui.SIDE*f+1,gui.SIDE-2,gui.SIDE-2,2,2);
                        }else{
                            g.drawRoundRect(gui.SIDE*c+1,gui.SIDE*f+1,gui.SIDE-2,gui.SIDE-2,2,2);    
                        }
                    }else {
                        if (theCity.getItem(f,c).isActive()){
                            g.fillOval(gui.SIDE*c+1,gui.SIDE*f+1,gui.SIDE-2,gui.SIDE-2);
                        } else {
                            g.drawOval(gui.SIDE*c+1,gui.SIDE*f+1,gui.SIDE-2,gui.SIDE-2);
                        }
                    }
                    if (theCity.getItem(f,c).isAgent()){
                        g.setColor(Color.red);
                        if (((Agent)theCity.getItem(f,c)).isHappy()){
                            g.drawString("u",gui.SIDE*c+6,gui.SIDE*f+15);
                        } else if (((Agent)theCity.getItem(f,c)).isIndifferent()){ 
                            g.drawString("_",gui.SIDE*c+7,gui.SIDE*f+10);
                        } else if (((Agent)theCity.getItem(f,c)).isDissatisfied()){
                            g.drawString("~",gui.SIDE*c+6,gui.SIDE*f+17);
                        }
                    }    
                }
            }
        }
    }
}