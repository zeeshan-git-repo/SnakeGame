# Nokia Snake Game - Spring Boot Edition

A classic Snake game implementation using Spring Boot, inspired by the iconic Nokia phone games.

## Features

- 🐍 Classic snake gameplay mechanics
- 🎮 Nokia-style keypad controls (2, 4, 6, 8)
- 🏆 Score tracking and level progression
- ⚡ Increasing game speed with levels
- 🎨 Retro Nokia-inspired UI design
- 📱 Responsive design for mobile devices
- 🕹️ Web-based interface with HTML5 Canvas
- 🔄 Real-time game state updates

## Technologies Used

- **Backend**: Spring Boot 3.2.0, Java 17
- **Frontend**: HTML5, CSS3, JavaScript
- **Template Engine**: Thymeleaf
- **Database**: H2 (in-memory)
- **Build Tool**: Maven

## Game Rules

1. **Objective**: Control the snake to eat food and grow longer
2. **Controls**: 
   - Use arrow keys OR Nokia keypad numbers (2=Up, 4=Left, 6=Right, 8=Down)
   - Space bar to pause/resume
   - Enter to start game
3. **Scoring**: 
   - +10 points for each food eaten
   - Level increases every 50 points
   - Game speed increases with each level
4. **Game Over**: When snake hits walls or itself

## How to Run

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. **Clone/Download the project**
   ```bash
   cd "https://github.com/zeeshan-git-repo/SnakeGame"
   ```

2. **Build the project**
   ```bash
   mvn clean compile
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Open in browser**
   - Navigate to: `http://localhost:8080`
   - The game will start automatically

### Alternative: Run as JAR

```bash
mvn clean package
java -jar target/snake-game-0.0.1-SNAPSHOT.jar
```

## API Endpoints

### Game Management
- `POST /api/game/create` - Create a new game
- `GET /api/game/{gameId}` - Get game state
- `POST /api/game/{gameId}/start` - Start the game
- `POST /api/game/{gameId}/pause` - Pause/Resume game
- `POST /api/game/{gameId}/reset` - Reset game

### Game Controls
- `POST /api/game/{gameId}/direction` - Change snake direction
  ```json
  {
    "direction": "UP|DOWN|LEFT|RIGHT"
  }
  ```

## Project Structure

```
src/
├── main/
│   ├── java/com/snakegame/
│   │   ├── SnakeGameApplication.java     # Main application
│   │   ├── controller/
│   │   │   ├── GameController.java       # REST API controller
│   │   │   └── WebController.java        # Web page controller
│   │   ├── model/
│   │   │   ├── Direction.java            # Movement directions
│   │   │   ├── Game.java                 # Main game logic
│   │   │   ├── GameState.java            # Game states enum
│   │   │   ├── Position.java             # Position coordinates
│   │   │   └── Snake.java                # Snake entity
│   │   └── service/
│   │       └── GameService.java          # Game management service
│   └── resources/
│       ├── application.properties        # Configuration
│       └── templates/
│           └── index.html               # Game UI
└── pom.xml                              # Maven dependencies
```

## Game Features

### Nokia-Style Controls
- **2** - Move Up (▲)
- **4** - Move Left (◄)
- **6** - Move Right (►)
- **8** - Move Down (▼)
- **5** - Center key (decorative)

### Visual Elements
- Retro green-on-black color scheme
- Grid-based game board (20x20)
- Snake with eyes on the head
- Circular red food
- Game over modal
- Score and level display

### Game Mechanics
- Snake starts with 3 segments
- Food spawns randomly (avoiding snake body)
- Snake grows when eating food
- Speed increases every 50 points
- Collision detection for walls and self
- Smooth animations at 100ms intervals

## Customization

### Modify Game Settings
Edit the `Game.java` class to change:
- Board size (`BOARD_WIDTH`, `BOARD_HEIGHT`)
- Initial speed (`gameSpeed`)
- Score per food
- Level progression

### Styling
Edit the CSS in `index.html` to customize:
- Colors and themes
- Canvas size
- Button styles
- Responsive breakpoints

## Troubleshooting

### Common Issues

1. **Port 8080 already in use**
   ```bash
   # Change port in application.properties
   server.port=8081
   ```

2. **Java version compatibility**
   ```bash
   java -version  # Ensure Java 17+
   ```

3. **Maven build issues**
   ```bash
   mvn clean install -U
   ```

## Future Enhancements

- [ ] High score persistence
- [ ] Multiple difficulty levels
- [ ] Power-ups and special foods
- [ ] Sound effects
- [ ] Multiplayer support
- [ ] Mobile app version
- [ ] Different game modes

## Contributing

Feel free to submit issues and enhancement requests!

## License

This project is created for educational purposes as part of JRTP Batch training.

---

**Enjoy the nostalgic Nokia Snake experience! 🐍📱**
