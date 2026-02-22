<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>JavaFX Notepad (NPAD)</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background-color: #f4f6f8;
            color: #333;
            line-height: 1.6;
        }
        h1, h2, h3 {
            color: #2c3e50;
        }
        .container {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }
        code {
            background-color: #eee;
            padding: 5px;
            border-radius: 5px;
        }
        pre {
            background-color: #272822;
            color: #f8f8f2;
            padding: 15px;
            border-radius: 8px;
            overflow-x: auto;
        }
        ul {
            margin-left: 20px;
        }
        .badge {
            display: inline-block;
            padding: 5px 10px;
            background-color: #3498db;
            color: white;
            border-radius: 5px;
            font-size: 14px;
        }
        footer {
            margin-top: 40px;
            font-size: 14px;
            color: #777;
        }
    </style>
</head>
<body>

<div class="container">

    <h1>📝 JavaFX Notepad (NPAD)</h1>

    <p>
        A lightweight desktop text editor built with <strong>JavaFX</strong>, inspired by the classic 
        <strong>Microsoft Windows Notepad</strong>. 
        This application allows users to open, edit, and save text files through a simple and clean interface.
    </p>

    <h2>🚀 Features</h2>
    <ul>
        <li>📂 Open existing text files</li>
        <li>💾 Save text content to a file</li>
        <li>🖊 Edit text in a multi-line text area</li>
        <li>🗂 File selection using native file chooser dialogs</li>
        <li>⚡ Simple, fast, and minimal design</li>
    </ul>

    <h2>🛠 Built With</h2>
    <ul>
        <li>Java (JDK 8 or higher recommended)</li>
        <li>JavaFX</li>
        <li>NetBeans IDE (FXML-based project structure)</li>
    </ul>

    <h2>📁 Project Structure</h2>

    <pre>
test_npad/
│
├── FXMLDocumentController.java
├── FXMLDocument.fxml
├── Test_NPAD.java
└── resources/
    </pre>

    <h2>📌 How It Works</h2>

    <h3>🔓 Open File</h3>
    <ul>
        <li>Uses FileChooser</li>
        <li>Reads file content using Scanner</li>
        <li>Displays content inside the TextArea</li>
    </ul>

    <h3>💾 Save File</h3>
    <ul>
        <li>Uses FileChooser</li>
        <li>Writes content from TextArea using FileWriter</li>
    </ul>

    <h2>▶️ How to Run</h2>
    <ol>
        <li>Clone the repository:
            <pre>git clone https://github.com/yourusername/javafx-notepad.git</pre>
        </li>
        <li>Open the project in NetBeans (or your preferred IDE).</li>
        <li>Make sure JavaFX is properly configured.</li>
        <li>Run the project.</li>
    </ol>

    <h2>⚠️ Requirements</h2>
    <ul>
        <li>Java JDK 8+</li>
        <li>JavaFX SDK (if using JDK 11+)</li>
        <li>IDE with JavaFX support (NetBeans recommended)</li>
    </ul>

    <h2>🔮 Future Improvements</h2>
    <ul>
        <li>✂ Cut / Copy / Paste</li>
        <li>🔍 Find and Replace</li>
        <li>🌙 Dark mode</li>
        <li>📄 New File option</li>
        <li>🔤 Font customization</li>
        <li>🔔 Error handling for null file selection</li>
        <li>🧹 Code optimization (StringBuilder instead of String concatenation)</li>
    </ul>

    <h2>🧑‍💻 Author</h2>
    <p><strong>CYB3R_W0LF</strong></p>

    <h2>📜 License</h2>
    <p>This project is open-source and available under the MIT License.</p>

    <footer>
        © 2026 CYB3R_W0LF | JavaFX Notepad Project
    </footer>

</div>

</body>
</html>
