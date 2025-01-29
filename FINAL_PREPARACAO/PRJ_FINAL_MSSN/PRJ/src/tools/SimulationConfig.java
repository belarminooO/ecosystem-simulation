package tools;

import ecosystem.WorldConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimulationConfig extends JFrame {

    private JTextField preyField;
    private JTextField predatorField;

    public SimulationConfig() {
        setTitle("Configuração da Simulação");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 720);


        JPanel backgroundPanel = new JPanel() {
            private Image backgroundImage = new ImageIcon("C:\\Users\\user\\Desktop\\FINAL_PREPARACAO\\PRJ_FINAL_MSSN\\PRJ\\src\\ECS.png").getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };



        backgroundPanel.setLayout(new BorderLayout());
        setContentPane(backgroundPanel);




        JPanel inputPanel = new JPanel();
        inputPanel.setOpaque(false);
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setAlignmentX(Component.CENTER_ALIGNMENT);



        JLabel preyLabel = new JLabel("Número de Presas:");
        preyLabel.setForeground(Color.BLACK);
        preyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


        preyField = new JTextField(String.valueOf(WorldConstants.INI_PREY_POPULATION));
        preyField.setMaximumSize(new Dimension(200, 30));
        preyField.setAlignmentX(Component.CENTER_ALIGNMENT);


        JLabel predatorLabel = new JLabel("Número de Predadores:");
        predatorLabel.setForeground(Color.BLACK);
        predatorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


        predatorField = new JTextField(String.valueOf(WorldConstants.INI_PREDATOR_POPULATION));
        predatorField.setMaximumSize(new Dimension(200, 30));
        predatorField.setAlignmentX(Component.CENTER_ALIGNMENT);


        inputPanel.add(Box.createVerticalStrut(100));
        inputPanel.add(preyLabel);
        inputPanel.add(Box.createVerticalStrut(10));
        inputPanel.add(preyField);
        inputPanel.add(Box.createVerticalStrut(20));
        inputPanel.add(predatorLabel);
        inputPanel.add(Box.createVerticalStrut(10));
        inputPanel.add(predatorField);

        backgroundPanel.add(inputPanel, BorderLayout.CENTER);



        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);

        JButton startButton = new JButton("Iniciar Simulação");
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    int preyCount = Integer.parseInt(preyField.getText());
                    int predatorCount = Integer.parseInt(predatorField.getText());



                    if (preyCount < 0 || predatorCount < 0) {
                        JOptionPane.showMessageDialog(SimulationConfig.this,
                                "Os valores para presas e predadores devem ser números positivos.",
                                "Erro de Entrada",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }


                    WorldConstants.INI_PREY_POPULATION = preyCount;
                    WorldConstants.INI_PREDATOR_POPULATION = predatorCount;


                    SimulationConfig.this.setVisible(false);
                    SimulationConfig.this.dispose();


                    ProcessingSetup.startSimulation();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(SimulationConfig.this,
                            "Por favor insira valores válidos para presas e predadores.",
                            "Erro de Entrada",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        buttonPanel.add(startButton);

        JButton rulesButton = new JButton("Controlos");
        rulesButton.addActionListener(e -> showRules());
        buttonPanel.add(rulesButton);



        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SimulationConfig::new);
    }
    private void showRules() {
        JFrame rulesFrame = new JFrame("Controlos do Jogo");
        rulesFrame.setSize(400, 300);
        rulesFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextArea rulesText = new JTextArea();
        rulesText.setText("""
            Controlos do Jogo:
            - Adicionar Presa: a ou A
            - Aumentar Velocidade Presa: +
            - Diminuir Velocidade Presa: -
            - Adicionar Predador: s ou S
            - Aumentar Velocidade Predador: m ou M
            - Diminuir Velocidade Predador: l ou L
            """);
        rulesText.setEditable(false);
        rulesText.setLineWrap(true);
        rulesText.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(rulesText);
        rulesFrame.add(scrollPane);

        rulesFrame.setLocationRelativeTo(this);

        rulesFrame.setVisible(true);
    }


}
