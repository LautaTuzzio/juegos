// TA-TE-TÍ en 2D - Processing
// Actividad 17 - PWD 7° 2° B

int[][] board = new int[3][3];
boolean xTurn = true;
boolean gameEnded = false;
int winner = 0; // 0: sin ganador, 1: X gana, 2: O gana, 3: empate
String currentPlayer = "X";
boolean showWinLine = false;
int winLine = -1; // Para identificar la línea ganadora
PVector winStart, winEnd; // Coordenadas de la línea ganadora

void setup() {
  size(400, 500);
  for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
      board[i][j] = 0;
    }
  }
}

void draw() {
  background(240, 248, 255);
  drawBoard();
  checkWin();
  drawUI();
  
  if (showWinLine && gameEnded) {
    drawWinningLine();
  }
}

void drawBoard() {
  // Dibujar líneas del tablero
  stroke(50);
  strokeWeight(3);
  
  // Líneas verticales
  for (int i = 1; i < 3; i++) {
    line(i * 100 + 50, 50, i * 100 + 50, 350);
  }
  
  // Líneas horizontales
  for (int i = 1; i < 3; i++) {
    line(50, i * 100 + 50, 350, i * 100 + 50);
  }
  
  // Dibujar fichas
  for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
      if (board[i][j] == 1) {
        drawX(i, j);
      } else if (board[i][j] == 2) {
        drawO(i, j);
      }
    }
  }
}

void drawX(int i, int j) {
  stroke(220, 20, 60); // Rojo
  strokeWeight(6);
  float x = i * 100 + 100;
  float y = j * 100 + 100;
  line(x - 30, y - 30, x + 30, y + 30);
  line(x - 30, y + 30, x + 30, y - 30);
}

void drawO(int i, int j) {
  stroke(30, 144, 255); // Azul
  strokeWeight(6);
  noFill();
  float x = i * 100 + 100;
  float y = j * 100 + 100;
  ellipse(x, y, 60, 60);
}

void drawUI() {
  // Fondo para la interfaz
  fill(50, 50, 70);
  rect(0, 370, width, 130);
  
  // Título
  fill(255);
  textAlign(CENTER);
  textSize(24);
  text("TA-TE-TÍ", width/2, 30);
  
  if (!gameEnded) {
    // Mostrar turno actual
    fill(255);
    textSize(18);
    text("Turno del jugador: " + currentPlayer, width/2, 400);
  } else {
    // Mostrar resultado
    fill(255, 255, 100);
    textSize(20);
    if (winner == 1) {
      text("¡GANA JUGADOR X!", width/2, 400);
    } else if (winner == 2) {
      text("¡GANA JUGADOR O!", width/2, 400);
    } else if (winner == 3) {
      text("¡EMPATE!", width/2, 400);
    }
    
    // Botón de reinicio
    fill(100, 200, 100);
    rect(width/2 - 60, 430, 120, 40, 5);
    fill(255);
    textAlign(CENTER);
    textSize(16);
    text("REINICIAR", width/2, 455);
  }
}

void drawWinningLine() {
  stroke(255, 215, 0); // Dorado
  strokeWeight(8);
  line(winStart.x, winStart.y, winEnd.x, winEnd.y);
}

void mousePressed() {
  if (gameEnded) {
    // Verificar si se hizo clic en el botón de reinicio
    if (mouseX > width/2 - 60 && mouseX < width/2 + 60 && 
        mouseY > 430 && mouseY < 470) {
      resetGame();
    }
    return;
  }
  
  // Verificar si el clic está dentro del tablero
  if (mouseX < 50 || mouseX > 350 || mouseY < 50 || mouseY > 350) {
    return;
  }
  
  int i = (mouseX - 50) / 100;
  int j = (mouseY - 50) / 100;
  
  if (i >= 0 && i < 3 && j >= 0 && j < 3 && board[i][j] == 0) {
    board[i][j] = xTurn ? 1 : 2;
    xTurn = !xTurn;
    currentPlayer = xTurn ? "X" : "O";
  }
}

void resetGame() {
  for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
      board[i][j] = 0;
    }
  }
  xTurn = true;
  currentPlayer = "X";
  gameEnded = false;
  winner = 0;
  showWinLine = false;
}

void checkWin() {
  // Verificar filas
  for (int i = 0; i < 3; i++) {
    if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
      winner = board[i][0];
      gameEnded = true;
      winStart = new PVector(100 + i * 100, 80);
      winEnd = new PVector(100 + i * 100, 320);
      showWinLine = true;
      return;
    }
  }
  
  // Verificar columnas
  for (int j = 0; j < 3; j++) {
    if (board[0][j] != 0 && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
      winner = board[0][j];
      gameEnded = true;
      winStart = new PVector(80, 100 + j * 100);
      winEnd = new PVector(320, 100 + j * 100);
      showWinLine = true;
      return;
    }
  }
  
  // Verificar diagonal principal
  if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
    winner = board[0][0];
    gameEnded = true;
    winStart = new PVector(80, 80);
    winEnd = new PVector(320, 320);
    showWinLine = true;
    return;
  }
  
  // Verificar diagonal secundaria
  if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
    winner = board[0][2];
    gameEnded = true;
    winStart = new PVector(80, 320);
    winEnd = new PVector(320, 80);
    showWinLine = true;
    return;
  }
  
  // Verificar empate
  boolean full = true;
  for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
      if (board[i][j] == 0) {
        full = false;
        break;
      }
    }
  }
  
  if (full && winner == 0) {
    winner = 3; // Empate
    gameEnded = true;
  }
}