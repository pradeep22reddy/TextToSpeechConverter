# Text-to-Speech Converter

## Project Description

The Text-to-Speech Converter is a Java-based desktop application that converts written text into spoken audio. It uses Java Swing to provide a simple graphical user interface (GUI) and the FreeTTS library to generate speech.

Users can enter text, select an available voice, adjust speech speed and pitch, listen to the generated speech, and export audio files.

## Features

- **Text Input:** Enter or paste text into the application.
- **Voice Selection:** Select an available speech voice.
- **Speech Speed Control:** Adjust how fast the text is spoken.
- **Pitch Control:** Change the pitch of the generated voice.
- **Speak Button:** Convert text into speech and play it.
- **Stop Button:** Stop speech playback.
- **Clear Button:** Remove the entered text.
- **Audio Export:** Save generated speech as a WAV audio file.

## Technologies Used

- **Programming Language:** Java
- **IDE:** IntelliJ IDEA Community Edition
- **JDK:** Java 25
- **GUI Framework:** Java Swing
- **Speech Engine:** FreeTTS
- **Build Tool:** Maven

## Project Structure

```text
TextToSpeechConverter/
│
├── src/
│   └── main/
│       └── java/
│           └── TextToSpeechConverter.java
│
├── pom.xml
│
└── README.md
```

## Prerequisites

Before running this project, install:

1. Java Development Kit (JDK 25)
2. IntelliJ IDEA Community Edition
3. Maven (or use the Maven wrapper provided by IntelliJ)

## Dependencies

This project uses the FreeTTS library for speech generation.

Add the required FreeTTS dependencies to your `pom.xml` file.

## How to Run the Project

1. Clone or download this repository.
2. Open IntelliJ IDEA.
3. Select **File → Open**.
4. Choose the `TextToSpeechConverter` project folder.
5. Allow Maven to download the required dependencies.
6. Open `TextToSpeechConverter.java`.
7. Click the **Run** button.
8. The Text-to-Speech Converter window will appear.
9. Enter text and click **Speak** to hear the generated speech.

## How to Use

1. Launch the application.
2. Enter the text you want to convert into speech.
3. Select an available voice.
4. Adjust the speed and pitch using the sliders.
5. Click the **Speak** button to listen.
6. Click **Stop** to stop playback.
7. Click **Clear** to remove the text.
8. Use the audio export option to save speech as a WAV file.

## Applications

- Helping users listen to written content.
- Supporting language learning and pronunciation practice.
- Improving accessibility for people who prefer audio content.
- Converting written notes into spoken audio.
- Creating basic voice-based learning materials.

## Future Enhancements

- Add support for multiple languages.
- Include more natural-sounding voices.
- Support MP3 audio export.
- Add pause and resume functionality.
- Improve the graphical user interface.
- Add text file upload functionality.

## Author

**Developed by:** [Your Name]

## License

This project is developed for educational and learning purposes.