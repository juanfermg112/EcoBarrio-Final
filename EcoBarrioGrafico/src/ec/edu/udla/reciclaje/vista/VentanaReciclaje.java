package ec.edu.udla.reciclaje.vista;

import ec.edu.udla.reciclaje.datos.GestionarDatos;
import ec.edu.udla.reciclaje.modelo.Material;
import javax.swing.JOptionPane;

/**
 * @author Juanfer
 */
public class VentanaReciclaje extends javax.swing.JFrame {

    /**
     * Constructor: Se ejecuta al abrir la ventana
     */
    public VentanaReciclaje() {
        initComponents();
        
        // --- CÓDIGO PARA LLENAR EL COMBOBOX AUTOMÁTICAMENTE ---
        try {
            GestionarDatos gestor = new GestionarDatos();
            java.util.List<Material> lista = gestor.obtenerMateriales();

            cmbMateriales.removeAllItems(); // Limpiar items por defecto

            for(Material m : lista) {
                // Formato visual: "1 - Carton ($0.5)"
                String texto = m.getId() + " - " + m.getNombre() + " ($" + m.getPuntosPorKilo() + ")";
                cmbMateriales.addItem(texto);
            }
        } catch (Exception e) {
            System.out.println("Error al cargar materiales: " + e.getMessage());
        }
    }

    /**
     * Este método es generado automáticamente por NetBeans.
     * Contiene el diseño visual.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnConfirmar = new javax.swing.JButton();
        txtCedula = new javax.swing.JTextField();
        txtPeso = new javax.swing.JTextField();
        // CORRECCIÓN: Inicializamos como JComboBox
        cmbMateriales = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE); // DISPOSE para no cerrar todo el programa
        setTitle("Registrar Reciclaje");

        jLabel1.setText("Cedula Vecino:");
        jLabel2.setText("Material:");
        jLabel3.setText("Peso (KG):");

        btnConfirmar.setText("Confirmar Entrega");
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });

        // Diseño básico (Layout) - Copiado de tu estructura original
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtCedula)
                    .addComponent(txtPeso)
                    .addComponent(cmbMateriales, 0, 150, Short.MAX_VALUE)) // Ancho ajustado
                .addContainerGap(50, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(100, Short.MAX_VALUE)
                .addComponent(btnConfirmar)
                .addGap(100, 100, 100))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbMateriales, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtPeso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(btnConfirmar)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null); // Centrar ventana
    }// </editor-fold>                        

    /**
     * Lógica del Botón Confirmar
     */
    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {                                             
        try {
            // 1. Validaciones básicas
            if(txtCedula.getText().isEmpty() || txtPeso.getText().isEmpty()) {
                 JOptionPane.showMessageDialog(this, "Llene todos los campos");
                 return;
            }
            
            String cedula = txtCedula.getText();
            double peso = Double.parseDouble(txtPeso.getText());
            
            // 2. Obtener datos del Combo
            if(cmbMateriales.getSelectedItem() == null) return;
            
            String seleccion = cmbMateriales.getSelectedItem().toString(); // Ej: "1 - Carton ($0.5)"
            
            // Cortar texto para sacar ID y Precio
            String[] partes = seleccion.split(" - ");
            int idMaterial = Integer.parseInt(partes[0]); 
            
            String precioTexto = seleccion.split("\\$")[1].replace(")", "");
            double precio = Double.parseDouble(precioTexto);
            
            double puntos = peso * precio;

            // 3. Guardar en BD
            GestionarDatos gestor = new GestionarDatos();
            boolean exito = gestor.registrarReciclaje(cedula, idMaterial, peso, puntos);
            
            if(exito) {
                JOptionPane.showMessageDialog(this, "✅ Éxito! Puntos ganados: " + puntos);
                this.dispose(); // Cerrar ventana
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error: Verifique que la cédula exista.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El peso debe ser un número válido.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }                                            

    /**
     * Main para pruebas individuales
     */
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaReciclaje.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new VentanaReciclaje().setVisible(true);
        });
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnConfirmar;
    // CORRECCIÓN: Definido como JComboBox
    private javax.swing.JComboBox<String> cmbMateriales;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtPeso;
    // End of variables declaration                   
}