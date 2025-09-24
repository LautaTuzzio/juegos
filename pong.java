// PADDLE 3D - Processing
// Actividad 17 - PWD 7° 2° B

PVector ballPos, ballSpeed;
float ballRadius = 15;
PVector paddle1Pos, paddle2Pos;
float paddleWidth = 15, paddleHeight = 80, paddleDepth = 15;
float paddleSpeed = 6;
int score1 = 0, score2 = 0;
boolean gameStarted = false;
float cameraAngle = 0;

void setup() {
  size(800, 500, P3D);
  ballPos = new PVector(width / 2, height / 2, 0);
  ballSpeed = new PVector(4, 3, 2);
  paddle1Pos = new PVector(30, height / 2 - paddleHeight / 2, 0);
  paddle2Pos = new PVector(width - 45, height / 2 - paddleHeight / 2, 0);
}

void draw() {
  background(10, 15, 25);
  setupLights();
  setupCamera();
  
  if (!gameStarted) {
    drawStartScreen();
    return;
  }
  
  // Mover pelota
  ballPos.add(ballSpeed);
  
  // Colisiones con paredes superior e inferior
  if (ballPos.y - ballRadius <= 50 || ballPos.y + ballRadius >= height - 50) {
    ballSpeed.y *= -1;
  }
  
  // Colisiones en Z
  if (ballPos.z > 50 || ballPos.z < -50) {
    ballSpeed.z *= -1;
  }
  
  // Control de raquetas
  controlPaddles();
  
  // Verificar colisiones con raquetas
  checkPaddleCollisions();
  
  // Verificar goles
  checkGoals();
  
  // Dibujar todo
  drawField();
  drawBall();
  drawPaddles();
  drawUI();
}

void setupLights() {
  // Luz ambiental
  ambientLight(50, 50, 80);
  
  // Luz direccional principal
  directionalLight(200, 200, 255, -0.5, 0.3, -1);
  
  // Luces puntuales para efectos
  pointLight(255, 150, 100, ballPos.x, ballPos.y, ballPos.z + 30);
  pointLight(100, 255, 150, width/2, height/2, 100);
}

void setupCamera() {
  // Cámara con ligera rotación automática
  cameraAngle += 0.005;
  camera(width/2 + cos(cameraAngle) * 50, height/2 - 100, 200,
         width/2, height/2, 0,
         0, 1, 0);
}

void drawStartScreen() {
  camera(width/2, height/2 - 100, 200,
         width/2, height/2, 0,
         0, 1, 0);
         
  fill(255, 255, 100);
  textAlign(CENTER);
  textSize(32);
  text("PADDLE 3D", width/2, height/2 - 50);
  
  fill(255);
  textSize(16);
  text("Jugador 1: W/S    Jugador 2: ↑/↓", width/2, height/2);
  text("Presiona ESPACIO para comenzar", width/2, height/2 + 30);
}

void drawField() {
  // Campo de juego
  pushMatrix();
  fill(20, 40, 20);
  stroke(100, 255, 100);
  strokeWeight(2);
  translate(width/2, height/2, -10);
  box(width - 60, height - 100, 20);
  popMatrix();
  
  // Línea central
  pushMatrix();
  fill(150, 255, 150);
  noStroke();
  translate(width/2, height/2, 5);
  box(4, height - 100, 2);
  popMatrix();
  
  // Bordes
  stroke(255);
  strokeWeight(3);
  // Borde superior
  line(30, 50, 0, width - 30, 50, 0);
  // Borde inferior
  line(30, height - 50, 0, width - 30, height - 50, 0);
}

void drawBall() {
  pushMatrix();
  translate(ballPos.x, ballPos.y, ballPos.z);
  
  // Efecto de brillo
  fill(255, 100, 100);
  noStroke();
  sphere(ballRadius);
  
  // Halo alrededor de la pelota
  fill(255, 50, 50, 100);
  sphere(ballRadius + 5);
  popMatrix();
}

void drawPaddles() {
  // Raqueta 1 (Izquierda)
  pushMatrix();
  translate(paddle1Pos.x, paddle1Pos.y + paddleHeight/2, paddle1Pos.z);
  fill(100, 150, 255);
  stroke(150, 200, 255);
  strokeWeight(1);
  box(paddleWidth, paddleHeight, paddleDepth);
  popMatrix();
  
  // Raqueta 2 (Derecha)
  pushMatrix();
  translate(paddle2Pos.x, paddle2Pos.y + paddleHeight/2, paddle2Pos.z);
  fill(255, 150, 100);
  stroke(255, 200, 150);
  strokeWeight(1);
  box(paddleWidth, paddleHeight, paddleDepth);
  popMatrix();
}

void drawUI() {
  // Cambiar a renderizado 2D para el UI
  camera();
  hint(DISABLE_DEPTH_TEST);
  
  // Marcador
  fill(255, 255, 100);
  textAlign(CENTER);
  textSize(24);
  text(score1 + " - " + score2, width/2, 30);
  
  // Nombres de jugadores
  fill(100, 150, 255);
  textAlign(LEFT);
  textSize(16);
  text("Jugador 1", 20, 30);
  
  fill(255, 150, 100);
  textAlign(RIGHT);
  text("Jugador 2", width - 20, 30);
  
  // Controles
  fill(255);
  textAlign(CENTER);
  textSize(12);
  text("W/S: Jugador 1    ↑/↓: Jugador 2    R: Reiniciar    ESPACIO: Pausa", width/2, height - 20);
  
  hint(ENABLE_DEPTH_TEST);
}

void controlPaddles() {
  // Jugador 1 (W/S)
  if (keyPressed) {
    if (key == 'w' || key == 'W') {
      paddle1Pos.y -= paddleSpeed;
    }
    if (key == 's' || key == 'S') {
      paddle1Pos.y += paddleSpeed;
    }
    
    // Jugador 2 (Flechas)
    if (keyCode == UP) {
      paddle2Pos.y -= paddleSpeed;
    }
    if (keyCode == DOWN) {
      paddle2Pos.y += paddleSpeed;
    }
  }
  
  // Limitar movimiento de raquetas
  paddle1Pos.y = constrain(paddle1Pos.y, 50, height - 50 - paddleHeight);
  paddle2Pos.y = constrain(paddle2Pos.y, 50, height - 50 - paddleHeight);
}

void checkPaddleCollisions() {
  // Colisión con raqueta 1
  if (ballPos.x - ballRadius <= paddle1Pos.x + paddleWidth/2 &&
      ballPos.y >= paddle1Pos.y && ballPos.y <= paddle1Pos.y + paddleHeight &&
      ballSpeed.x < 0) {
    ballSpeed.x *= -1.1; // Acelerar un poco
    ballSpeed.y += random(-1, 1); // Añadir variación
    ballSpeed.z += random(-1, 1);
  }
  
  // Colisión con raqueta 2
  if (ballPos.x + ballRadius >= paddle2Pos.x - paddleWidth/2 &&
      ballPos.y >= paddle2Pos.y && ballPos.y <= paddle2Pos.y + paddleHeight &&
      ballSpeed.x > 0) {
    ballSpeed.x *= -1.1; // Acelerar un poco
    ballSpeed.y += random(-1, 1); // Añadir variación
    ballSpeed.z += random(-1, 1);
  }
}

void checkGoals() {
  // Gol del jugador 2
  if (ballPos.x < 0) {
    score2++;
    resetBall();
  }
  
  // Gol del jugador 1
  if (ballPos.x > width) {
    score1++;
    resetBall();
  }
}

void resetBall() {
  ballPos = new PVector(width / 2, height / 2, random(-20, 20));
  ballSpeed = new PVector(random(-4, 4), random(-3, 3), random(-2, 2));
  if (abs(ballSpeed.x) < 2) ballSpeed.x = ballSpeed.x > 0 ? 3 : -3;
}

void keyPressed() {
  if (key == ' ') {
    gameStarted = !gameStarted;
  }
  
  if (key == 'r' || key == 'R') {
    score1 = 0;
    score2 = 0;
    resetBall();
  }
}