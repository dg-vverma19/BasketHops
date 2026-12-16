# Basket Hops

A Java Swing arcade game by Vivaan Verma. Time your jumps to drop the basketball through moving hoops. Every basket earns one point. The hoops speed up as you play, and the round ends after five misses.

<img src="FlappyBird/menu.png" alt="Basket Hops main menu" width="540">

## Play

- Choose **Play** and tap **Space** to jump. Release to fall.
- A missed hoop or hitting the ground counts as a miss.
- Choose **Custom** to select a ball and hoop. The green outlines mark your choices. Select **Back Home** to play with them.
- Open **Credits** and select **Back** to return to the menu.

## Run from source

Install a JDK with desktop support (Java 17 or newer). Open a terminal in the directory containing this README and run both commands.

```sh
javac -encoding UTF-8 FlappyBird/*.java
java -cp . FlappyBird.FlappyBird
```

The original Java package name is `FlappyBird`. Keep its folder name intact so Java can locate the images and sounds. No external Java libraries are required.

## Inside the game

[Player.java](FlappyBird/Player.java) compares the ball’s previous and current positions to detect a downward crossing. [GamePanel.java](FlappyBird/GamePanel.java) manages scoring, misses and difficulty. [FlappyBird.java](FlappyBird/FlappyBird.java) maps clickable regions to the menu artwork.

<img src="FlappyBird/customize.png" alt="Classic and Retro Purple basketball choices with Iconic and Arcade Style hoops" width="540">

## Audio

The jump and game-over sound effects are from Mixkit (Game Ball Tap 2073 and Player Losing or Failing 2042).
