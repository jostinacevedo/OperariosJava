
package vistas;

import javax.swing.*;
import java.awt.event.*;

import logica.Operario;
import logica.Procesos;
import data.ModeloDatos;

public class RegistroOperarioGUI extends JFrame implements ActionListener{

    JTextField txtDocumento,txtNombre,txtSueldo,txtAntiguedad;
    JLabel lblAumento,lblSueldoNuevo;

    JButton btnRegistrar,btnLimpiar,btnConsultar;

    Procesos procesos = new Procesos();
    ModeloDatos modelo = new ModeloDatos();

    public RegistroOperarioGUI(){

        setTitle("Registro Operario");
        setSize(400,350);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Documento");
        l1.setBounds(20,20,100,25);
        add(l1);

        txtDocumento = new JTextField();
        txtDocumento.setBounds(120,20,200,25);
        add(txtDocumento);

        JLabel l2 = new JLabel("Nombre");
        l2.setBounds(20,60,100,25);
        add(l2);

        txtNombre = new JTextField();
        txtNombre.setBounds(120,60,200,25);
        add(txtNombre);

        JLabel l3 = new JLabel("Sueldo");
        l3.setBounds(20,100,100,25);
        add(l3);

        txtSueldo = new JTextField();
        txtSueldo.setBounds(120,100,200,25);
        add(txtSueldo);

        JLabel l4 = new JLabel("Antiguedad");
        l4.setBounds(20,140,100,25);
        add(l4);

        txtAntiguedad = new JTextField();
        txtAntiguedad.setBounds(120,140,200,25);
        add(txtAntiguedad);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(20,180,100,30);
        add(btnRegistrar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(140,180,100,30);
        add(btnLimpiar);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(260,180,100,30);
        add(btnConsultar);

        lblAumento = new JLabel("Aumento:");
        lblAumento.setBounds(20,230,200,25);
        add(lblAumento);

        lblSueldoNuevo = new JLabel("Sueldo Nuevo:");
        lblSueldoNuevo.setBounds(20,260,200,25);
        add(lblSueldoNuevo);

        btnRegistrar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnConsultar.addActionListener(this);
    }

    public void registrar(){

        Operario op = new Operario();

        op.setDocumento(txtDocumento.getText());
        op.setNombre(txtNombre.getText());
        op.setSueldo(Double.parseDouble(txtSueldo.getText()));
        op.setAntiguedad(Integer.parseInt(txtAntiguedad.getText()));

        procesos.calcularSueldoNuevo(op);

        lblAumento.setText("Aumento: " + op.getAumento() + "%");
        lblSueldoNuevo.setText("Sueldo Nuevo: " + op.getSueldoNuevo());

        JOptionPane.showMessageDialog(null,modelo.registrar(op));
    }

    public void limpiar(){

        txtDocumento.setText("");
        txtNombre.setText("");
        txtSueldo.setText("");
        txtAntiguedad.setText("");

        lblAumento.setText("Aumento:");
        lblSueldoNuevo.setText("Sueldo Nuevo:");
    }

    public void consultar(){

        Operario op = modelo.consultar(txtDocumento.getText());

        if(op!=null){

            txtNombre.setText(op.getNombre());
            txtSueldo.setText(op.getSueldo()+"");
            txtAntiguedad.setText(op.getAntiguedad()+"");

            lblAumento.setText("Aumento: "+op.getAumento()+"%");
            lblSueldoNuevo.setText("Sueldo Nuevo: "+op.getSueldoNuevo());

        }else{
            JOptionPane.showMessageDialog(null,"Operario no encontrado");
        }
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource()==btnRegistrar){
            registrar();
        }

        if(e.getSource()==btnLimpiar){
            limpiar();
        }

        if(e.getSource()==btnConsultar){
            consultar();
        }
    }
}
