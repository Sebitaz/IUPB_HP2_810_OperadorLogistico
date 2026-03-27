import Servicios.EnvioServicio;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import modelos.TipoEnvio;

public class FrmOperador extends JFrame{

    JPanel pnlEditarEnvio;
    JButton btnAgregarEnvio, btnRetirarEnvio;
    ImageIcon icono;
    Image img; 
    JTextField txtCliente, txtCodigo, txtPeso, txtDistancia;
    JTable tblEnvios;
    JComboBox cmbTipoEnvio;

    public FrmOperador() {

        setTitle("Operador Logistico");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JToolBar tbFirst = new JToolBar();

        btnAgregarEnvio = new JButton();
        icono = new ImageIcon(getClass().getResource("/imagenes/LogoAgregar.png"));
        img = icono.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH);
        btnAgregarEnvio.setIcon(new ImageIcon(img));
        btnAgregarEnvio.setToolTipText("Agregar Envío");
        btnAgregarEnvio.addActionListener(e -> {
            btnAgregarEnvioClick();
        });
        tbFirst.add(btnAgregarEnvio);

        btnRetirarEnvio = new JButton();
        icono = new ImageIcon(getClass().getResource("/imagenes/LogoEliminar.png"));
        img = icono.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH);
        btnRetirarEnvio.setIcon(new ImageIcon(img));
        btnRetirarEnvio.setToolTipText("Retirar Envío");
        btnRetirarEnvio.addActionListener(e -> {
            btnRetirarEnvioClick();
        });
        tbFirst.add(btnRetirarEnvio);

        JPanel pnlEnvios = new JPanel();
        pnlEnvios.setLayout(new BoxLayout(pnlEnvios, BoxLayout.Y_AXIS));

        pnlEditarEnvio = new JPanel();
        pnlEditarEnvio.setPreferredSize(new Dimension(pnlEditarEnvio.getWidth(), 100));
        pnlEditarEnvio.setLayout(null);

        JLabel lblCodigo = new JLabel("Codigo");
        lblCodigo.setBounds(10, 10, 100, 25);
        pnlEditarEnvio.add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(110, 10, 100, 25);
        pnlEditarEnvio.add(txtCodigo);

        JLabel lblCliente = new JLabel("Cliente");
        lblCliente.setBounds(10, 40, 100, 25);
        pnlEditarEnvio.add(lblCliente);

        txtCliente = new JTextField();
        txtCliente.setBounds(110, 40, 100, 25);
        pnlEditarEnvio.add(txtCliente);

        JLabel lblPeso = new JLabel("Peso");
        lblPeso.setBounds(10, 70, 100, 25);
        pnlEditarEnvio.add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setBounds(110, 70, 100, 25);
        pnlEditarEnvio.add(txtPeso);

        JLabel lblTipo = new JLabel("Tipo");
        lblTipo.setBounds(220, 10, 100, 25);
        pnlEditarEnvio.add(lblTipo);

        cmbTipoEnvio = new JComboBox();
        cmbTipoEnvio.setBounds(320, 10, 100, 25);

        DefaultComboBoxModel mdlTipoEnvio = new DefaultComboBoxModel(TipoEnvio.values());
        cmbTipoEnvio.setModel(mdlTipoEnvio);
        pnlEditarEnvio.add(cmbTipoEnvio);

        JLabel lblDistancia = new JLabel("Distancia en Km");
        lblDistancia.setBounds(220, 40, 100, 25);
        lblDistancia.setVisible(true);
        pnlEditarEnvio.add(lblDistancia);

        txtDistancia = new JTextField();
        txtDistancia.setBounds(320, 40, 100, 25);
        txtDistancia.setVisible(true);
        pnlEditarEnvio.add(txtDistancia);

        JButton btnGuardarEnvio = new JButton("Guardar");
        btnGuardarEnvio.setBounds(220, 70, 100, 25);
        btnGuardarEnvio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnGuardarEnvioClick();
            }
        });
        pnlEditarEnvio.add(btnGuardarEnvio);

        JButton btnCancelarEnvio = new JButton("Cancelar");
        btnCancelarEnvio.setBounds(320, 70, 100, 25);
        btnCancelarEnvio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnCancelarEnvioClick();
            }
        });
        pnlEditarEnvio.add(btnCancelarEnvio);

        add(tbFirst, BorderLayout.NORTH);

        pnlEnvios.setLayout(new BoxLayout(pnlEnvios, BoxLayout.Y_AXIS));

        pnlEditarEnvio.setVisible(false);
        pnlEnvios.add(pnlEditarEnvio);

        pnlEnvios.add(Box.createRigidArea(new Dimension(0, 10)));

        tblEnvios = new JTable();
        JScrollPane spListaEnvios = new JScrollPane(tblEnvios);

        spListaEnvios.setPreferredSize(new Dimension(750, 250));

        EnvioServicio.mostrar(tblEnvios);

        pnlEnvios.add(spListaEnvios);

        add(pnlEnvios, BorderLayout.CENTER);

    }

    private void btnAgregarEnvioClick() {
        pnlEditarEnvio.setVisible(true);
        // tp.setSelectedIndex(0);

    }

    private void btnCancelarEnvioClick() {
        pnlEditarEnvio.setVisible(false);

    }

    private void btnGuardarEnvioClick() {
        pnlEditarEnvio.setVisible(false);
        TipoEnvio tipoEnvio = (TipoEnvio) cmbTipoEnvio.getSelectedItem();
        EnvioServicio.agregar(tipoEnvio, txtCodigo.getText(), txtCliente.getText(), Double.parseDouble(txtPeso.getText()), Double.parseDouble(txtDistancia.getText()));
        EnvioServicio.mostrar(tblEnvios);

        txtCodigo.setText("");
        txtCliente.setText("");
        txtPeso.setText("");
        txtDistancia.setText("");
        cmbTipoEnvio.setSelectedIndex(0);
    }

    private void btnRetirarEnvioClick() {
        int filaSeleccionada = tblEnvios.getSelectedRow();
    
        if (filaSeleccionada >= 0) {
            EnvioServicio.eliminar(filaSeleccionada);

            EnvioServicio.mostrar(tblEnvios);
        } 
        else {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Seleccione un envío para retirar.", 
                "Atención", 
                javax.swing.JOptionPane.WARNING_MESSAGE);
        }
    }
}
