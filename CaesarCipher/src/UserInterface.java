import Alphabets.Alphabet;
import Alphabets.AlphabetEN;
import Alphabets.AlphabetRU;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

public class UserInterface extends JFrame {
    public static String mode;
    public static String language;

    public static CardLayout cardLayout;
    public static JPanel cardPanel;

    public UserInterface() {
        super("Шифр Цезаря");
    }

    public void UI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        cardPanel.add(StartPanel(), "PanelStart");
        cardPanel.add(EncryptPanel(), "PanelEncrypt");
        cardPanel.add(DecryptPanel(), "PanelDecrypt");

        add(cardPanel);

        setVisible(true);
    }

    public JPanel StartPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Панели
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel panel_Continue = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        // Компоненты для панели настроек
        JComboBox<String> combo_Box_mode = new JComboBox<>();
        combo_Box_mode.addItem("Шифровать");
        combo_Box_mode.addItem("Расшифровать");
        inputPanel.add(combo_Box_mode);

        JComboBox<String> combo_Box_language = new JComboBox<>();
        combo_Box_language.addItem("RU");
        combo_Box_language.addItem("EN");
        inputPanel.add(combo_Box_language);

        JButton button = new JButton();
        button.setAction(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mode = (String) combo_Box_mode.getSelectedItem();
                language = (String) combo_Box_language.getSelectedItem();
                if (Objects.equals(mode, "Шифровать"))
                    cardLayout.show(cardPanel, "PanelEncrypt");
                else
                    cardLayout.show(cardPanel, "PanelDecrypt");
            }
        });
        button.setText("Далее ->");
        panel_Continue.add(button);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(panel_Continue, BorderLayout.SOUTH);

        return panel;
    }

    public JPanel EncryptPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Панель для ввода данных
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));

        inputPanel.add(new JLabel("Путь к файлу с текстом:"));
        JTextField field_file_path_1 = new JTextField("C:\\Users\\Максим\\IdeaProjects\\CaesarCipher\\src\\text");
        inputPanel.add(field_file_path_1);

        inputPanel.add(new JLabel("Ключ:"));
        JTextField field_key = new JTextField();
        inputPanel.add(field_key);

        inputPanel.add(new JLabel("Путь к файлу для записи:"));
        JTextField field_file_path_2 = new JTextField("C:\\Users\\Максим\\IdeaProjects\\CaesarCipher\\src\\cipher.txt");
        inputPanel.add(field_file_path_2);

        // Панель для кнопок
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton encryptButton = new JButton();
        encryptButton.setAction(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processFile(field_file_path_1.getText(), field_file_path_2.getText(), field_key.getText());
            }
        });
        encryptButton.setText("Зашифровать");
        buttonPanel.add(encryptButton);

        // Добавление компонентов на основную панель
        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    public JPanel DecryptPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Панель для ввода данных
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));

        inputPanel.add(new JLabel("Путь к файлу с шифром:"));
        JTextField field_file_path_1 = new JTextField("C:\\Users\\Максим\\IdeaProjects\\CaesarCipher\\src\\text");
        inputPanel.add(field_file_path_1);

        inputPanel.add(new JLabel("Ключ:"));
        JTextField field_key = new JTextField();
        inputPanel.add(field_key);

        inputPanel.add(new JLabel("Путь к файлу для записи:"));
        JTextField field_file_path_2 = new JTextField("C:\\Users\\Максим\\IdeaProjects\\CaesarCipher\\src\\cipher.txt");
        inputPanel.add(field_file_path_2);

        // Панель для кнопок
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton decryptButton = new JButton();
        decryptButton.setAction(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processFile(field_file_path_1.getText(), field_file_path_2.getText(), field_key.getText());
            }
        });
        decryptButton.setText("Расшифровать");
        buttonPanel.add(decryptButton);

        // Добавление компонентов на основную панель
        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    public boolean processFile(String filePathText, String filePathCipher, String key_str) {
        if (filePathText.isEmpty() || filePathCipher.isEmpty() || key_str.isEmpty())
            JOptionPane.showMessageDialog(this, "Вы что-то не ввели!", "Ошибка", JOptionPane.ERROR_MESSAGE);

        File fileCipher = new File(filePathCipher);
        int key;

        if (!fileCipher.exists()) {
            JOptionPane.showMessageDialog(this, "Такого файла для записи нет", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try {
            key = Integer.parseInt(key_str);
        } catch (NumberFormatException _) {
            JOptionPane.showMessageDialog(this, "Введенный ключ не число", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        String text;

        try {
            text = new String(Files.readAllBytes(Paths.get(filePathText)));
        } catch (IOException _) {
            JOptionPane.showMessageDialog(this, "Такого файла с текстом нет", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        String cipher;
        Alphabet alphabet = Objects.equals(language, "RU") ? new AlphabetRU() : new AlphabetEN();

        if (Objects.equals(mode, "Шифровать"))
            cipher = CaesarCipher.encrypt(alphabet, text, key);
        else
            cipher = CaesarCipher.decrypt(alphabet, text, key);

        try (FileWriter fw = new FileWriter(fileCipher)) {
            fw.write(cipher);
        } catch (IOException _) {}

        JOptionPane.showMessageDialog(this, "Действие выполнено", "Успех", JOptionPane.INFORMATION_MESSAGE);
        return true;
    }
}