# ♞ xadrez
 
A Java chess simulator that never saw an AI.
  
## Project Structure
 
```
com.example/
├── piece.java       # Base class for chess pieces
├── cavalo.java      # 
├── ...
├── tabuleiro.java   # The 8×8 board
└── jogo.java        # Game loop and entry point
```
  
## How to Run
 
Requires Java
 
```bash
# Compile
javac com/example/*.java
 
# Run
java com.example.jogo
```
 
Or use Maven/your IDE of choice if you have a `pom.xml` set up.
 
---
 
## Cute board
```
  a1  a2  a3  a4  a5  a6  a7  a8
  b1  b2  b3  b4  b5  b6  b7  b8
  c1  c2  c3  c4  c5  c6  c7  c8
  d1  d2  d3  d4  d5  d6  d7  d8
  e1  e2  e3  e4  e5  e6  e7  e8
  f1  f2  f3  f4  f5  f6  f7  f8
  g1  g2  g3  g4  g5  g6  g7  g8
  h1  h2  h3  h4  h5  h6  h7  h8  
```
> *"It works on my machine."*