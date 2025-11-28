package com.mycompany.locadorayan.view;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class RenderizadorCor extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        
        String texto = (value != null) ? value.toString().toUpperCase() : "";
        
        // Define a cor do fundo baseada no texto
        switch (texto) {
            case "VERMELHO": c.setBackground(Color.RED); c.setForeground(Color.WHITE); break;
            case "AZUL":     c.setBackground(Color.BLUE); c.setForeground(Color.WHITE); break;
            case "PRETO":    c.setBackground(Color.BLACK); c.setForeground(Color.WHITE); break;
            case "BRANCO":   c.setBackground(Color.WHITE); c.setForeground(Color.BLACK); break;
            case "VERDE":    c.setBackground(Color.GREEN); c.setForeground(Color.BLACK); break;
            case "PRATA":    c.setBackground(Color.LIGHT_GRAY); c.setForeground(Color.BLACK); break;
            default:         
                c.setBackground(table.getBackground());
                c.setForeground(table.getForeground());
        }
        
        // Mantém a seleção azul se a linha estiver clicada
        if (isSelected) {
            c.setBackground(table.getSelectionBackground());
            c.setForeground(table.getSelectionForeground());
        }
        
        return c;
    }
}