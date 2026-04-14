package ReloadTTApp;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.awt.*;
import java.awt.event.*;

public class ReloadTTApp extends JFrame  {

    private JPanel sidebar;
    private JPanel contentPanel;
    private List<JPanel> submenus = new ArrayList<>(); // lista para manejar todos los submenús
    
    public ReloadTTApp() {
        setTitle("RELOADTT");
        setSize(1097, 777);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());

        // Panel lateral (sidebar)
        sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(30, 30, 30));
        sidebar.setPreferredSize(new Dimension(300, getHeight()));
        
        
        // LOGO ARRIBA DEL (sidebar)
        ImageIcon logoIcon = new ImageIcon("src/resources/logo.png"); // ruta de tu imagen
       
        // Escalar la imagen para que se ajuste al panel
        Image img = logoIcon.getImage().getScaledInstance(300, 230, Image.SCALE_SMOOTH);
        logoIcon = new ImageIcon(img);

        JLabel logoLabel = new JLabel(logoIcon);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(Box.createRigidArea(new Dimension(0, 15))); // espacio arriba
        sidebar.add(logoLabel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 50))); // espacio debajo del logo
       
        // Botones principales
        addSidebarButton("INICIO");
        addSidebarButtonConSubmenu("PRODUCTOS", new String[]{"CONSULTAR", "MODIFICAR", "REGISTRAR"});
        addSidebarButtonConSubmenu("VENTAS", new String[]{"RESUMEN DE VENTAS", "REPORTE DE VENTAS"});
        addSidebarButtonConSubmenu("CONFIGURACIÓN", new String[]{"CONFIG. DESCUENTOS", "CONFIG. OBSEQUIOS"});
        addSidebarButton("RECOMENDACIONES");
        addSidebarButtonConSubmenu("AYUDA", new String[]{"ACERCA DE TIENDA"});
        addSidebarButton("CERRAR SESIÓN");

        // Panel de contenido
        contentPanel = new JPanel();
        contentPanel.setBackground(new Color(50, 50, 50));
        contentPanel.add(new JLabel("Bienvenido a ReloadTT", JLabel.CENTER));
        contentPanel.setForeground(Color.WHITE);

        getContentPane().add(sidebar, BorderLayout.WEST);
        getContentPane().add(contentPanel, BorderLayout.CENTER);
    }

    private void addSidebarButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(250, 40));
        button.setBackground(new Color(60, 60, 60));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);

        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(button);
    }

    private void addSidebarButtonConSubmenu(String text, String[] opciones) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(250, 40));
        button.setBackground(new Color(60, 60, 60));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);

        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(button);

        // Submenú oculto inicialmente
        JPanel submenu = new JPanel();
        submenu.setLayout(new BoxLayout(submenu, BoxLayout.Y_AXIS));
        submenu.setBackground(new Color(45, 45, 45));
        submenu.setVisible(false);

        for (String opt : opciones) {
            JButton subBtn = new JButton(opt);
            subBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            subBtn.setMaximumSize(new Dimension(200, 30));
            subBtn.setBackground(new Color(80, 80, 80));
            subBtn.setForeground(Color.LIGHT_GRAY);
            submenu.add(subBtn);

            // Acción de ejemplo: mostrar texto en el panel central
            subBtn.addActionListener(e -> {
                contentPanel.removeAll();
                contentPanel.add(new JLabel("Has seleccionado: " + opt, JLabel.CENTER));
                contentPanel.revalidate();
                contentPanel.repaint();
            });
        }

        sidebar.add(submenu);

        // Acción para desplegar/ocultar submenú
        button.addActionListener(e -> {
            submenu.setVisible(!submenu.isVisible());
            sidebar.revalidate();
            sidebar.repaint();
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ReloadTTApp app = new ReloadTTApp();
            app.setVisible(true);
        });
    }
}