package com.chatbot;

import com.chatbot.exception.FileOperationException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Handles persistence of conversation history to text files.
 */
public class FileManager {

    private static final DateTimeFormatter FILE_TIMESTAMP =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private final Path outputDirectory;

    public FileManager(Path outputDirectory) {
        this.outputDirectory = outputDirectory;
    }

    public Path saveChatHistory(ChatHistory history) throws FileOperationException {
        return saveChatHistory(history, generateDefaultFileName());
    }

    public Path saveChatHistory(ChatHistory history, String fileName) throws FileOperationException {
        try {
            if (!Files.exists(outputDirectory)) {
                Files.createDirectories(outputDirectory);
            }
            Path filePath = outputDirectory.resolve(fileName);
            List<String> lines = history.toExportLines();
            Files.write(filePath, lines, StandardCharsets.UTF_8);
            return filePath;
        } catch (IOException e) {
            throw new FileOperationException("Failed to save chat history", e);
        }
    }

    public List<String> loadChatHistory(Path filePath) throws FileOperationException {
        try {
            if (!Files.exists(filePath)) {
                throw new FileOperationException("File not found: " + filePath);
            }
            return Files.readAllLines(filePath, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new FileOperationException("Failed to load chat history", e);
        }
    }

    public String generateDefaultFileName() {
        return "chat_" + LocalDateTime.now().format(FILE_TIMESTAMP) + ".txt";
    }

    public Path getOutputDirectory() {
        return outputDirectory;
    }
}
