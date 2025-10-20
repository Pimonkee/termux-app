package com.termux.app.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;
import com.termux.R;

/**
 * Activity for the AI Assistant feature.
 * This provides a simple chat interface for users to interact with an AI assistant.
 */
public class AIAssistantActivity extends AppCompatActivity {

    private EditText mMessageInput;
    private MaterialButton mSendButton;
    private LinearLayout mChatMessagesContainer;
    private ScrollView mChatScrollView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_assistant);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        mMessageInput = findViewById(R.id.message_input);
        mSendButton = findViewById(R.id.send_button);
        mChatMessagesContainer = findViewById(R.id.chat_messages_container);
        mChatScrollView = findViewById(R.id.chat_scroll_view);

        mSendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMessage();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    /**
     * Sends a message to the AI assistant and displays the response.
     */
    private void sendMessage() {
        String message = mMessageInput.getText().toString().trim();
        if (message.isEmpty()) {
            return;
        }

        // Display user message
        addMessageBubble(message, true);
        mMessageInput.setText("");

        // Simulate AI response (in a real implementation, this would call an AI service)
        String response = generateAIResponse(message);
        addMessageBubble(response, false);

        // Scroll to bottom
        mChatScrollView.post(new Runnable() {
            @Override
            public void run() {
                mChatScrollView.fullScroll(View.FOCUS_DOWN);
            }
        });
    }

    /**
     * Adds a message bubble to the chat interface.
     * @param message The message text to display
     * @param isUser True if this is a user message, false if it's an AI response
     */
    private void addMessageBubble(String message, boolean isUser) {
        TextView messageView = new TextView(this);
        messageView.setText(message);
        messageView.setTextSize(14);
        messageView.setPadding(32, 24, 32, 24);
        
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 24);
        
        if (isUser) {
            // User message styling
            messageView.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_light, getTheme()));
            messageView.setTextColor(getResources().getColor(android.R.color.white, getTheme()));
            params.gravity = android.view.Gravity.END;
        } else {
            // AI message styling
            messageView.setBackgroundColor(getResources().getColor(android.R.color.darker_gray, getTheme()));
            messageView.setTextColor(getResources().getColor(android.R.color.white, getTheme()));
            params.gravity = android.view.Gravity.START;
        }
        
        messageView.setLayoutParams(params);
        mChatMessagesContainer.addView(messageView);
    }

    /**
     * Generates an AI response based on the user's message.
     * This is a simple implementation with predefined responses.
     * In a real implementation, this would call an AI service or model.
     * 
     * @param userMessage The user's input message
     * @return The AI's response
     */
    private String generateAIResponse(String userMessage) {
        String lowerMessage = userMessage.toLowerCase();
        
        // Basic command help responses
        if (lowerMessage.contains("help") || lowerMessage.contains("command")) {
            return "I can help you with Termux commands! Some useful commands:\n\n" +
                   "• pkg install <package> - Install packages\n" +
                   "• pkg search <term> - Search for packages\n" +
                   "• ls - List files\n" +
                   "• cd <directory> - Change directory\n" +
                   "• cat <file> - View file contents\n" +
                   "• nano <file> - Edit files\n\n" +
                   "What would you like to know more about?";
        } else if (lowerMessage.contains("install") || lowerMessage.contains("package")) {
            return "To install packages in Termux, use:\n\n" +
                   "pkg install <package-name>\n\n" +
                   "For example: pkg install python\n\n" +
                   "You can search for available packages with:\n" +
                   "pkg search <search-term>";
        } else if (lowerMessage.contains("python")) {
            return "To install and use Python in Termux:\n\n" +
                   "1. pkg install python\n" +
                   "2. Run Python with: python\n" +
                   "3. Install pip packages: pip install <package>\n\n" +
                   "Python 3 is the default version in Termux.";
        } else if (lowerMessage.contains("git")) {
            return "To use Git in Termux:\n\n" +
                   "1. Install: pkg install git\n" +
                   "2. Clone repository: git clone <url>\n" +
                   "3. Configure: git config --global user.name \"Your Name\"\n" +
                   "4. Configure email: git config --global user.email \"email@example.com\"";
        } else if (lowerMessage.contains("storage") || lowerMessage.contains("permission")) {
            return "To access your device storage in Termux:\n\n" +
                   "1. Run: termux-setup-storage\n" +
                   "2. Grant storage permission when prompted\n" +
                   "3. Access storage at: ~/storage/\n\n" +
                   "This creates symlinks to various storage locations.";
        } else if (lowerMessage.contains("update") || lowerMessage.contains("upgrade")) {
            return "To update Termux packages:\n\n" +
                   "pkg update - Update package lists\n" +
                   "pkg upgrade - Upgrade all packages\n\n" +
                   "Or use both: pkg update && pkg upgrade";
        } else if (lowerMessage.contains("ssh")) {
            return "To set up SSH in Termux:\n\n" +
                   "1. Install: pkg install openssh\n" +
                   "2. Start server: sshd\n" +
                   "3. Set password: passwd\n" +
                   "4. Connect with: ssh -p 8022 <username>@localhost\n\n" +
                   "Note: SSH runs on port 8022 in Termux.";
        } else if (lowerMessage.contains("thank") || lowerMessage.contains("thanks")) {
            return "You're welcome! Feel free to ask if you need any more help with Termux!";
        } else if (lowerMessage.contains("hello") || lowerMessage.contains("hi")) {
            return "Hello! How can I assist you with Termux today?";
        }
        
        // Default response
        return "I'm your Termux AI assistant. I can help you with:\n\n" +
               "• Terminal commands\n" +
               "• Package installation\n" +
               "• Programming languages (Python, Git, etc.)\n" +
               "• Storage and permissions\n" +
               "• SSH setup\n\n" +
               "What would you like to know?";
    }
}
