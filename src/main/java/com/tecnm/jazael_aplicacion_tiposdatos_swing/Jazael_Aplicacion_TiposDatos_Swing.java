package com.tecnm.jazael_aplicacion_tiposdatos_swing;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.*;
import java.awt.event.*;

public class Jazael_Aplicacion_TiposDatos_Swing extends JFrame{
    
    
    public Jazael_Aplicacion_TiposDatos_Swing(){
        setTitle("Tipos de dato en java");
        setSize(400,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton btnInts = crearBoton("Dato tipo Int", "Los ints son números enteros", "Ej: int x = 5;");
        JButton btnDoubles = crearBoton("Dato tipo Double", "Los doubles son números decimales", "Ej: double y = 3.14;");
        JButton btnStrings = crearBoton("Dato tipo String", "Los strings son cadenas de texto", "Ej: String texto = \"Hola\";");
        JButton btnByte = crearBoton("Dato tipo Byte", "Los bytes son números enteros de 8 bits", "Ej: byte b = 10;");
        JButton btnShort = crearBoton("Dato tipo Short", "Los shorts son números enteros de 16 bits", "Ej: short s = 1000;");
        JButton btnInt = crearBoton("Dato tipo Int", "Los ints son números enteros de 32 bits", "Ej: int x = 5;");
        JButton btnLong = crearBoton("Dato tipo Long", "Los longs son números enteros de 64 bits", "Ej: long l = 100000L;");
        JButton btnFloat = crearBoton("Dato tipo Float", "Los floats son números decimales de precisión simple", "Ej: float f = 3.14f;");
        JButton btnDouble = crearBoton("Dato tipo Double", "Los doubles son números decimales de precisión doble", "Ej: double d = 3.14159;");
        JButton btnChar = crearBoton("Dato tipo Char", "Los chars son caracteres individuales", "Ej: char c = 'A';");
        JButton btnBoolean = crearBoton("Dato tipo Boolean", "Los booleans solo pueden ser true o false", "Ej: boolean flag = true;");
        JButton btnString = crearBoton("Dato tipo String", "Los strings son cadenas de texto", "Ej: String texto = \"Hola\";");

        panel.add(btnByte);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnShort);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnInt);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnLong);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnFloat);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnDouble);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnChar);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnBoolean);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnString);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnInts);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnDoubles);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(btnStrings);


        add(panel);
    }
    
    private JButton crearBoton(String titulo, String descripcion, String ejemplo) {
        JButton btn = new JButton(titulo);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new VentanaSecundaria(Jazael_Aplicacion_TiposDatos_Swing.this, titulo, descripcion, ejemplo).setVisible(true);
                setVisible(false);
            }
        });
        return btn;
    }
    
    public static class VentanaSecundaria extends JFrame {
        public VentanaSecundaria(Jazael_Aplicacion_TiposDatos_Swing ventanaPrincipal, String title, String descripcion, String ejemplo) {
            setTitle(title);
            setSize(400, 200);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            JLabel desc = new JLabel(descripcion);
            JTextArea ejemplos = new JTextArea(ejemplo);
            ejemplos.setEditable(false);
            ejemplos.setBackground(getBackground());

            JButton btnRegresar = new JButton("Regresar al Menú Principal");
            btnRegresar.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnRegresar.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    ventanaPrincipal.setVisible(true);
                    dispose();
                }
            });

            panel.add(desc);
            panel.add(Box.createRigidArea(new Dimension(0, 5)));
            panel.add(ejemplos);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
            panel.add(btnRegresar);

            add(panel);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Jazael_Aplicacion_TiposDatos_Swing().setVisible(true);
            }
        });
    }
                
}
