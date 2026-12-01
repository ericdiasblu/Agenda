package formularios;

import java.awt.BasicStroke;
import java.awt.Rectangle;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.ButtonModel;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.BasicFormattedTextFieldUI;
import javax.swing.plaf.basic.BasicTextFieldUI;
import javax.swing.plaf.basic.ComboPopup;

final class EstiloCadastro {

    private static final Color CONTORNO = new Color(0x738499);
    private static final Color TEXTO = new Color(0x202E40);
    private static final Color FOCO = new Color(0x2458C6);
    private static final Border BORDA_CAMPO = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(CONTORNO), BorderFactory.createEmptyBorder(1, 5, 1, 5));

    private EstiloCadastro() {
    }

    static void aplicar(JTextField campoBusca, JButton cadastrar, JButton deletar, JButton buscar,
            JComponent... campos) {
        int altura = campoBusca.getPreferredSize().height;
        estilizarCampo(campoBusca, altura);
        for (JComponent campo : campos) {
            estilizarCampo(campo, altura);
        }

        estilizarBotao(cadastrar, altura, Color.WHITE, new Color(0x173F95), new Color(0x2458C6),
                new Color(0x1D4AAE), new Color(0x183C8B));
        estilizarBotao(deletar, altura, new Color(0x9F2738), new Color(0xB96A75), new Color(0xFCECEF),
                new Color(0xF9DDE3), new Color(0xF4CAD3));
        estilizarBotao(buscar, altura, new Color(0x244575), CONTORNO, new Color(0xE8EFFB),
                new Color(0xD9E6FA), new Color(0xC5D8F5));
        buscar.setText(null);
        buscar.setIcon(new IconeBusca());
        buscar.getAccessibleContext().setAccessibleName("Buscar");
    }

    private static void estilizarCampo(JComponent campo, int altura) {
        if (campo instanceof JFormattedTextField formatado) {
            formatado.setUI(new BasicFormattedTextFieldUI());
        } else if (campo instanceof JTextField texto) {
            texto.setUI(new BasicTextFieldUI());
        } else if (campo instanceof JComboBox<?> lista) {
            lista.setUI(new ComboPlano());
        }
        campo.setBackground(Color.WHITE);
        campo.setForeground(TEXTO);
        campo.setBorder(BORDA_CAMPO);
        campo.setOpaque(true);
        campo.setPreferredSize(new Dimension(campo.getPreferredSize().width, altura));
    }

    private static void estilizarBotao(JButton botao, int altura, Color texto, Color borda, Color normal,
            Color destaque, Color pressionado) {
        int largura = botao.getPreferredSize().width;
        botao.setUI(new BotaoPlano(normal, destaque, pressionado));
        botao.setForeground(texto);
        botao.setBorder(BorderFactory.createLineBorder(borda));
        botao.setBorderPainted(true);
        botao.setContentAreaFilled(false);
        botao.setOpaque(false);
        botao.setRolloverEnabled(true);
        Dimension tamanho = new Dimension(largura, altura);
        botao.setMinimumSize(tamanho);
        botao.setPreferredSize(tamanho);
        botao.setMaximumSize(tamanho);
    }

    private static final class BotaoPlano extends BasicButtonUI {

        private final Color normal;
        private final Color destaque;
        private final Color pressionado;

        BotaoPlano(Color normal, Color destaque, Color pressionado) {
            this.normal = normal;
            this.destaque = destaque;
            this.pressionado = pressionado;
        }

        @Override
        public void paint(Graphics g, JComponent componente) {
            JButton botao = (JButton) componente;
            ButtonModel estado = botao.getModel();
            Graphics fundo = g.create();
            try {
                fundo.setColor(normal);
                if (!estado.isEnabled()) {
                    fundo.setColor(new Color(0xE4E7EB));
                } else if (estado.isPressed() && estado.isArmed()) {
                    fundo.setColor(pressionado);
                } else if (estado.isRollover()) {
                    fundo.setColor(destaque);
                }
                fundo.fillRect(0, 0, botao.getWidth(), botao.getHeight());

                if (botao.hasFocus() && botao.isFocusPainted()) {
                    fundo.setColor(botao.getForeground());
                    fundo.drawRect(2, 2, botao.getWidth() - 5, botao.getHeight() - 5);
                }
            } finally {
                fundo.dispose();
            }
            super.paint(g, componente);
        }
    }

    private static final class ComboPlano extends BasicComboBoxUI {

        @Override
        protected JButton createArrowButton() {
            JButton seta = new JButton(new IconeSeta());
            seta.setUI(new BasicButtonUI());
            seta.setForeground(TEXTO);
            seta.setBorder(BorderFactory.createMatteBorder(0, 1, 0, 0, CONTORNO));
            seta.setContentAreaFilled(false);
            seta.setOpaque(false);
            seta.setFocusable(false);
            return seta;
        }

        @Override
        protected ComboPopup createPopup() {
            BasicComboPopup lista = new BasicComboPopup(comboBox);
            lista.setBorder(BorderFactory.createLineBorder(CONTORNO));
            return lista;
        }

        @Override
        public void paintCurrentValue(Graphics g, Rectangle area, boolean foco) {
            super.paintCurrentValue(g, area, false);
            if (foco) {
                g.setColor(FOCO);
                g.drawRect(area.x, area.y, area.width - 1, area.height - 1);
            }
        }

        @Override
        public void paintCurrentValueBackground(Graphics g, Rectangle area, boolean foco) {
            g.setColor(comboBox.getBackground());
            g.fillRect(area.x, area.y, area.width, area.height);
        }
    }

    private static final class IconeSeta implements Icon {

        @Override
        public int getIconWidth() {
            return 8;
        }

        @Override
        public int getIconHeight() {
            return 5;
        }

        @Override
        public void paintIcon(Component componente, Graphics g, int x, int y) {
            g.setColor(componente.getForeground());
            g.fillPolygon(new int[] {x, x + 8, x + 4}, new int[] {y, y, y + 5}, 3);
        }
    }

    private static final class IconeBusca implements Icon {

        @Override
        public int getIconWidth() {
            return 14;
        }

        @Override
        public int getIconHeight() {
            return 14;
        }

        @Override
        public void paintIcon(Component componente, Graphics g, int x, int y) {
            Graphics2D icone = (Graphics2D) g.create();
            try {
                icone.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                icone.setColor(componente.getForeground());
                icone.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                icone.drawOval(x + 1, y + 1, 8, 8);
                icone.drawLine(x + 8, y + 8, x + 12, y + 12);
            } finally {
                icone.dispose();
            }
        }
    }
}
