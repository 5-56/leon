# Leon AI Mobile App

A modern Android mobile application for the Leon AI personal assistant, built with Jetpack Compose and following Material Design 3 principles.

## Features

### 🤖 AI Assistant
- **Voice Interaction**: Speech-to-text and text-to-speech capabilities
- **Natural Conversations**: Chat with Leon using natural language
- **Smart Responses**: Context-aware responses powered by Leon's AI

### 🎮 Games & Entertainment
- **Akinator**: Mind-reading game with the genie
- **Guess the Number**: Interactive number guessing game
- **Rock Paper Scissors**: Classic game with Leon
- **Random Number Generator**: Get random numbers for various purposes

### 📝 Productivity Tools
- **Todo Lists**: Create and manage multiple todo lists
- **Task Management**: Add, complete, and organize tasks
- **Productivity Tracking**: Keep track of your daily tasks

### 🛠️ Utilities
- **Time & Date**: Get current time, date, and timezone information
- **Weather**: Weather information and forecasts
- **News**: GitHub trends and Product Hunt trends
- **Translator**: Language translation capabilities
- **Speed Test**: Internet speed testing
- **Timer**: Set and manage timers

### 🔧 Skills Management
- **Modular Skills**: Enable/disable different Leon skills
- **Custom Skills**: Support for custom skill development
- **Skill Categories**: Organized by functionality (Games, Productivity, Utilities, etc.)

### 🔒 Privacy & Security
- **Offline Mode**: Work completely offline for privacy
- **Local Storage**: Chat history and data stored locally
- **Secure Communication**: Encrypted communication with Leon server

## Technical Architecture

### 🏗️ Architecture
- **MVVM Pattern**: Model-View-ViewModel architecture
- **Jetpack Compose**: Modern UI toolkit
- **Material Design 3**: Latest design system
- **Hilt Dependency Injection**: Clean dependency management

### 📱 UI Components
- **Chat Interface**: Modern chat UI with message bubbles
- **Voice Controls**: Animated voice input button
- **Navigation**: Bottom navigation with multiple screens
- **Settings**: Comprehensive settings management
- **Responsive Design**: Adapts to different screen sizes

### 🔌 Backend Integration
- **REST API**: HTTP communication with Leon server
- **WebSocket**: Real-time communication for voice features
- **Retrofit**: Type-safe HTTP client
- **OkHttp**: Efficient networking

### 💾 Data Management
- **Room Database**: Local SQLite database
- **DataStore**: Modern preferences storage
- **Repository Pattern**: Clean data access layer
- **Offline Support**: Full offline functionality

## Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24+ (Android 7.0)
- Kotlin 1.9.10+
- Leon AI server running on localhost:1337

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd LeonMobileApp
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the LeonMobileApp folder
   - Click "OK"

3. **Configure the server**
   - Update the server URL in `NetworkModule.kt` if needed
   - Ensure Leon AI server is running on the specified URL

4. **Build and Run**
   - Click "Build" → "Make Project"
   - Connect an Android device or start an emulator
   - Click "Run" → "Run 'app'"

### Configuration

#### Server Settings
- Default server URL: `http://localhost:1337`
- WebSocket URL: `ws://localhost:1337/ws`
- Configurable in Settings screen

#### Permissions
The app requires the following permissions:
- `RECORD_AUDIO`: For voice input
- `INTERNET`: For server communication
- `ACCESS_NETWORK_STATE`: For connection monitoring

## Usage

### 🗣️ Voice Interaction
1. Tap the microphone button to start voice input
2. Speak your message clearly
3. Leon will process and respond to your request

### 💬 Text Chat
1. Type your message in the text input field
2. Press Enter or tap Send to send the message
3. Leon will respond with text or voice

### 📝 Todo Management
1. Navigate to the Todo screen
2. Create new lists by tapping the + button
3. Add items to lists by tapping "Add Item"
4. Mark items as complete by checking the checkbox

### ⚙️ Settings
1. Go to Settings screen
2. Configure server URL if needed
3. Enable/disable voice features
4. Toggle offline mode
5. Clear chat history if needed

## Development

### Project Structure
```
app/
├── src/main/java/com/leonai/mobile/
│   ├── data/           # Data layer (API, database, models)
│   ├── di/             # Dependency injection modules
│   ├── service/        # Background services
│   ├── ui/             # UI layer (screens, components, theme)
│   └── MainActivity.kt # Main activity
├── src/main/res/       # Resources (strings, themes, layouts)
└── build.gradle       # App-level build configuration
```

### Key Components

#### Data Layer
- **LeonRepository**: Main repository for data operations
- **LeonApiService**: Retrofit interface for API calls
- **LeonDatabase**: Room database for local storage
- **Models**: Data classes for API responses and entities

#### UI Layer
- **Screens**: Chat, Skills, Todo, Settings screens
- **Components**: Reusable UI components
- **Navigation**: Navigation between screens
- **Theme**: Material Design 3 theming

#### Services
- **VoiceService**: Handles speech recognition and TTS
- **LeonBackendService**: Manages WebSocket connection

### Adding New Features

1. **Create new skill**
   - Add skill definition in `data/model/`
   - Implement API endpoint in `LeonApiService`
   - Add UI screen if needed
   - Update navigation

2. **Add new screen**
   - Create screen composable
   - Add ViewModel if needed
   - Update navigation
   - Add to main navigation

3. **Extend API**
   - Add new endpoints to `LeonApiService`
   - Update repository methods
   - Handle responses in ViewModels

## Troubleshooting

### Common Issues

#### Connection Issues
- Ensure Leon server is running
- Check server URL in settings
- Verify network connectivity
- Check firewall settings

#### Voice Issues
- Grant microphone permission
- Check audio settings
- Ensure good microphone quality
- Try different voice settings

#### Build Issues
- Clean and rebuild project
- Check Android SDK version
- Verify Kotlin version compatibility
- Update dependencies if needed

### Debug Mode
Enable debug logging by setting `BuildConfig.DEBUG` to true in build.gradle.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Acknowledgments

- Leon AI team for the amazing AI assistant
- Android team for Jetpack Compose
- Material Design team for the design system
- Open source community for various libraries

## Support

For support and questions:
- Check the troubleshooting section
- Review the documentation
- Open an issue on GitHub
- Contact the development team

---

**Leon AI Mobile App** - Bringing the power of Leon AI to your mobile device! 🚀