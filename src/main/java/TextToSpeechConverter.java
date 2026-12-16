import com.sun.speech.freetts.Voice;
import com.sun.speech.freetts.VoiceManager;
import com.sun.speech.freetts.audio.SingleFileAudioPlayer;

import javax.sound.sampled.AudioFileFormat;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class TextToSpeechConverter extends JFrame {

    // Text input area
    private JTextArea textArea;

    // Buttons
    private JButton speakButton;
    private JButton stopButton;
    private JButton exportButton;
    private JButton clearButton;

    // Sliders
    private JSlider speedSlider;
    private JSlider pitchSlider;

    // Voice selection
    private JComboBox<String> voiceBox;

    // Status label
    private JLabel statusLabel;

    // FreeTTS voice
    private Voice voice;

    // Current speech worker
    private SwingWorker<Void, Void> speechWorker;

    private volatile boolean stopRequested = false;


    // Constructor
    public TextToSpeechConverter() {

        setTitle("Text To Speech Converter");

        setSize(750, 600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));


        // Heading
        JLabel heading = new JLabel(
                "TEXT TO SPEECH CONVERTER",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        heading.setForeground(new Color(40, 80, 160));

        add(heading, BorderLayout.NORTH);


        // Main panel
        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );


        // Text area
        textArea = new JTextArea();

        textArea.setFont(new Font("Arial", Font.PLAIN, 17));

        textArea.setLineWrap(true);

        textArea.setWrapStyleWord(true);

        textArea.setText(
                "Hello! Welcome to our Text to Speech Converter. " +
                        "Enter your text and click the Speak button."
        );

        JScrollPane scrollPane = new JScrollPane(textArea);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Enter Your Text")
        );

        mainPanel.add(scrollPane, BorderLayout.CENTER);


        // Settings panel
        JPanel settingsPanel = new JPanel();

        settingsPanel.setLayout(new GridLayout(3, 2, 10, 10));

        settingsPanel.setBorder(
                BorderFactory.createTitledBorder("Speech Settings")
        );


        // Voice selection
        voiceBox = new JComboBox<>();

        voiceBox.addItem("kevin");

        voiceBox.addItem("kevin16");

        voiceBox.addItem("kal");


        settingsPanel.add(new JLabel("Select Voice:"));

        settingsPanel.add(voiceBox);


        // Speed slider
        speedSlider = new JSlider(80, 250, 150);

        speedSlider.setMajorTickSpacing(50);

        speedSlider.setPaintTicks(true);

        speedSlider.setPaintLabels(true);


        settingsPanel.add(new JLabel("Speech Speed:"));

        settingsPanel.add(speedSlider);


        // Pitch slider
        pitchSlider = new JSlider(50, 150, 100);

        pitchSlider.setMajorTickSpacing(25);

        pitchSlider.setPaintTicks(true);

        pitchSlider.setPaintLabels(true);


        settingsPanel.add(new JLabel("Voice Pitch:"));

        settingsPanel.add(pitchSlider);


        mainPanel.add(settingsPanel, BorderLayout.SOUTH);


        // Button panel
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );


        speakButton = new JButton("Speak");

        stopButton = new JButton("Stop");

        exportButton = new JButton("Export WAV");

        clearButton = new JButton("Clear");


        buttonPanel.add(speakButton);

        buttonPanel.add(stopButton);

        buttonPanel.add(exportButton);

        buttonPanel.add(clearButton);


        // Status label
        statusLabel = new JLabel("Ready");

        statusLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );


        // Add components
        add(mainPanel, BorderLayout.CENTER);

        // Create bottom panel
        JPanel bottomPanel = new JPanel();

        bottomPanel.setLayout(new BorderLayout());

// Add buttons
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);

// Add status label
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

// Add bottom panel to window
        add(bottomPanel, BorderLayout.SOUTH);


        // Button actions
        speakButton.addActionListener(e -> speakText());

        stopButton.addActionListener(e -> stopSpeech());

        exportButton.addActionListener(e -> exportAudio());

        clearButton.addActionListener(e -> clearText());


        // Initialize FreeTTS
        initializeVoice();


        setVisible(true);
    }


    // Initialize FreeTTS voice
    private void initializeVoice() {

        try {

            System.setProperty(
                    "freetts.voices",
                    "com.sun.speech.freetts.en.us.cmu_us_kal.KevinVoiceDirectory"
            );

            loadVoice();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Voice initialization failed: " + e.getMessage()
            );

        }
    }


    // Load selected voice
    private void loadVoice() {

        String selectedVoice =
                voiceBox.getSelectedItem().toString();

        VoiceManager manager = VoiceManager.getInstance();

        voice = manager.getVoice(selectedVoice);

        if (voice == null) {

            throw new IllegalStateException(
                    "Voice not found: " + selectedVoice
            );

        }

    }


    // Speak entered text
    private void speakText() {

        String text = textArea.getText().trim();

        if (text.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter some text!"
            );

            return;
        }

        stopRequested = false;

        speakButton.setEnabled(false);

        statusLabel.setText("Speaking...");


        speechWorker = new SwingWorker<Void, Void>() {

            @Override
            protected Void doInBackground() throws Exception {

                loadVoice();

                voice.allocate();

                applySettings();

                voice.speak(text);

                voice.deallocate();

                return null;
            }


            @Override
            protected void done() {

                speakButton.setEnabled(true);

                if (stopRequested) {

                    statusLabel.setText("Speech stopped.");

                } else {

                    statusLabel.setText("Speech completed.");

                }

            }

        };

        speechWorker.execute();
    }


    // Apply speech settings
    private void applySettings() {

        float speed = speedSlider.getValue();

        float pitch = pitchSlider.getValue();

        voice.setRate(speed);

        voice.setPitch(pitch);

    }


    // Stop speech
    private void stopSpeech() {

        stopRequested = true;

        if (voice != null) {

            voice.getAudioPlayer().cancel();

        }

        statusLabel.setText("Stopping speech...");

    }


    // Export speech as WAV file
    private void exportAudio() {

        String text = textArea.getText().trim();

        if (text.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter some text!"
            );

            return;
        }


        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setDialogTitle("Save Speech Audio");

        fileChooser.setSelectedFile(
                new File("speech.wav")
        );


        int result = fileChooser.showSaveDialog(this);


        if (result == JFileChooser.APPROVE_OPTION) {

            File selectedFile = fileChooser.getSelectedFile();

            String filePath = selectedFile.getAbsolutePath();

            if (!filePath.toLowerCase().endsWith(".wav")) {

                filePath += ".wav";

            }


            String finalPath = filePath;

            exportButton.setEnabled(false);

            statusLabel.setText("Generating audio file...");


            SwingWorker<Void, Void> worker =
                    new SwingWorker<Void, Void>() {

                        @Override
                        protected Void doInBackground() throws Exception {

                            loadVoice();

                            voice.allocate();

                            applySettings();


                            // Remove extension for audio player
                            String baseName = finalPath.substring(
                                    0,
                                    finalPath.length() - 4
                            );


                            // Create WAV audio player
                            SingleFileAudioPlayer audioPlayer =
                                    new SingleFileAudioPlayer(
                                            baseName,
                                            AudioFileFormat.Type.WAVE
                                    );


                            voice.setAudioPlayer(audioPlayer);


                            try {

                                voice.speak(text);

                            } finally {

                                audioPlayer.close();

                                voice.deallocate();

                            }

                            return null;
                        }


                        @Override
                        protected void done() {

                            exportButton.setEnabled(true);

                            try {

                                get();

                                statusLabel.setText(
                                        "WAV file exported successfully!"
                                );

                                JOptionPane.showMessageDialog(
                                        TextToSpeechConverter.this,
                                        "Audio saved successfully:\n" + finalPath
                                );

                            } catch (Exception ex) {

                                statusLabel.setText("Export failed.");

                                JOptionPane.showMessageDialog(
                                        TextToSpeechConverter.this,
                                        "Export error: " + ex.getMessage()
                                );

                            }

                        }

                    };

            worker.execute();

        }

    }


    // Clear text area
    private void clearText() {

        textArea.setText("");

        statusLabel.setText("Text cleared.");

    }


    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new TextToSpeechConverter();

        });

    }

}

