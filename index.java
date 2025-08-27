//https://youtu.be/uiHywpolIZg
//https://www.youtube.com/watch?v=4JkIs37a2JE
//arrow keys
boolean leftpress = false;
boolean rightpress = false;
boolean lastpress = false;
//images
PImage idleright;
PImage walkingright;
PImage idleleft;
PImage owright;
PImage walkingleft;
PImage owleft;
PImage couch;
PImage he;
PImage sit;
PImage tytd;
PImage hourglass;
PImage infinity;
PImage insane;
PImage skull;
PImage jaykayheart;
//character location
int jaykayX = 0;
boolean facing = false;
//is the game started
int game = 0;
boolean titlescreen = true;
boolean start = true;
boolean gameover = false;
boolean win = false;
//timer
int timer = 0;
int seconds = 0;
//are you hit
int stuntime = 100;
int hearts = 0;
//sound
//import processing.core.PApplet;
//import processing.sound.*;
//SoundFile music;

//import ddf.minim.*;
//Minim minim;
//AudioPlayer music, ow;

//import arb.soundcipher.*;
//SoundCipher sc = new SoundCipher(this);
//AudioClip music;

void setup(){
  size(1000,600);
  idleright = loadImage("jaykayidleright.png");
  walkingright = loadImage("jaykaywalkingright.png");
  idleleft = loadImage("jaykayidleleft.png");
  walkingleft = loadImage("jaykaywalkingleft.png");
  owleft = loadImage("jaykayowleft.png");
  owright = loadImage("jaykayowright.png");
  couch = loadImage("couch.png");
  he = loadImage("he.png");
  sit = loadImage("sit.png");
  tytd = loadImage("tytd.png");
  hourglass = loadImage("hourglass.png");
  infinity = loadImage("infinity.png");
  insane = loadImage("virtuallyinsane.png");
  skull = loadImage("skull.png");
  jaykayheart = loadImage("jaykayheart.png");
  //music = new SoundFile(this, "virtualinsanity.mp3");
  //println(music.isloaded());
  //music.play();

  
  //minim = new Minim(this);
  //music = minim.loadFile("virtualinsanity.mp3");
  //ow = minim.loadFile("ow.mp3");
  //music.play();

  //music = sc.loadAudioClip("virtualinsanity.mp3");
  
}

void draw(){
  thegame();
  if(keyPressed){
    if(key == 'r' || key == 'R'){
      background(200,200,255);
      leftpress = false;
      rightpress = false;
      lastpress = false;
      jaykayX = 0;
      facing = false;
      game = 0;
      titlescreen = true;
      start = true;
      gameover = false;
      win = false;
      timer = 0;
      seconds = 0;
      stuntime = 100;
      hearts = 0;
    }  
    if(key == 'j' || key == 'J'){
      imageMode(CENTER);
      image(he,500,300,1000,600);
    }
  }
}

void thegame(){
  if(game == 0){
    if(titlescreen == true){
      title();
    } else if(titlescreen == false){
      background(200,200,250);
      fill(0,0,50);
      textSize(30);
      text("alright space cowboy, there is an emergency on planet earth, the couches", 500,50);
      text("from the virtual insanity music video are revolting against jaykay, you must",500,100);
      text("help him drift along so he can see another seven days in sunny june.",500,150);
      textSize(20);
      text("(press R at any time to restart game)",500,170);
      imageMode(CENTER);
      image(tytd,200,350,250,250);
      image(hourglass,200,420,90,80);
      image(insane,500,350,250,150);
      image(skull,580,390,80,80);
      image(sit,800,350,250,150);
      image(infinity,800,400,150,100);
      textSize(20);
      if(mouseX > 75 && mouseX < 325){
        if(mouseY > 225 && mouseY < 525){
          fill(255,255,0);
          text("too young to die",200,500);
          text("(survive for 1 minute, 3 hearts)",200,520);
          fill(0,0,50);
          text("virtual insanity",500,450);
          text("(survive for 1 minute, 1 heart)",500,470);
          text("stillness in time",800,450);
          text("(no lives, no timer)",800,470);
        } else{
          fill(0,0,50);
          text("too young to die",200,500);
          text("(survive for 1 minute, 3 hearts)",200,520);
          text("virtual insanity",500,450);
          text("(survive for 1 minute, 1 heart)",500,470);
          text("stillness in time",800,450);
          text("(no lives, no timer)",800,470);
        }
      } else if(mouseX > 375 && mouseX < 625){
        if(mouseY > 275 && mouseY < 480){
          fill(0,0,50);
          text("too young to die",200,500);
          text("(survive for 1 minute, 3 hearts)",200,520);
          fill(255,255,0);
          text("virtual insanity",500,450);
          text("(survive for 1 minute, 1 heart)",500,470);
          fill(0,0,50);
          text("stillness in time",800,450);
          text("(no lives, no timer)",800,470);
        } else{
          fill(0,0,50);
          text("too young to die",200,500);
          text("(survive for 1 minute, 3 hearts)",200,520);
          text("virtual insanity",500,450);
          text("(survive for 1 minute, 1 heart)",500,470);
          text("stillness in time",800,450);
          text("(no lives, no timer)",800,470);
        }
      } else if(mouseX > 675 && mouseX < 925){
        if(mouseY > 275 && mouseY < 480){
          fill(0,0,50);
          text("too young to die",200,500);
          text("(survive for 1 minute, 3 hearts)",200,520);
          text("virtual insanity",500,450);
          text("(survive for 1 minute, 1 heart)",500,470);
          fill(255,255,0);
          text("stillness in time",800,450);
          text("(no lives, no timer)",800,470);
        } else{
          fill(0,0,50);
          text("too young to die",200,500);
          text("(survive for 1 minute, 3 hearts)",200,520);
          text("virtual insanity",500,450);
          text("(survive for 1 minute, 1 heart)",500,470);
          text("stillness in time",800,450);
          text("(no lives, no timer)",800,470);
        }
      } else{
        fill(0,0,50);
        text("too young to die",200,500);
        text("(survive for 1 minute, 3 hearts)",200,520);
        text("virtual insanity",500,450);
        text("(survive for 1 minute, 1 heart)",500,470);
        text("stillness in time",800,450);
        text("(no lives, no timer)",800,470);
      }
      
    }
  } else if (game == 1 && win == false){
    if(hearts > 0){
      imageMode(CORNER);
      background(200,200,250);
      allmove();
      allcouch();
      heart();
      time();
    } else if(hearts == 0){
      gameoverscreen();
    } else if(win == true){
      gamewinscreen();
    }
  } else if (game == 2 && win == false){
    if(hearts > 0){
      imageMode(CORNER);
      background(200,200,250);
      allmove();
      allcouch(); 
      time();
    }
    if(hearts == 0){
      gameoverscreen();
    }
  } else if (game == 3){
    imageMode(CORNER);
    background(200,200,250);
    allmove();
    allcouch();
    infinitetimer();
  } else if(win == true){
    gamewinscreen();
  }
}

void infinitetimer(){
  timer = timer + 1;
  seconds = round(timer / 60);
  textSize(50);
  fill(0,0,50);
  text(seconds,500,50);
}
void time(){
  timer = timer + 1;
  seconds = round(timer / 60);
  textSize(50);
  fill(0,0,50);
  text(seconds,500,50);
  if(timer == 3600){
    win = true;
  }
}
void heart(){
  text("hearts:",35,11);
  if (hearts == 3){
    image(jaykayheart,0,10,50,50);
    image(jaykayheart,50,10,50,50);
    image(jaykayheart,100,10,50,50);
  }  
  if (hearts == 2){
    image(jaykayheart,0,10,50,50);
    image(jaykayheart,50,10,50,50);
  }  
  if (hearts == 1){
    image(jaykayheart,0,10,50,50);
  }
}
//game over screen
void gamewinscreen(){
  background(200,200,250);
  textSize(40);
  text("you saved jaykay and can look at the blue skies again",500,200);
  text("you are now on cloud 9",500,250);

}
void gameoverscreen(){
  background(200,200,250);
  textSize(40);
  text("you have failed to be jaykays lifeline, little L", 500,300);
  text("couches have now invaded every corner of the earth", 500,370)
  gameover = true;
}
//title screen
void title(){
  textAlign(CENTER);
  imageMode(CENTER);
  background(200,200,255);
  fill(0,0,50);
  textSize(90);
  text("virtual insanity the game",width/2,100);
  rectMode(CENTER);
  fill(255);
  //rect(width/2,height/2+70,500,70);
  if(mouseX > 250 && mouseX < 750){
    if (mouseY > 335 && mouseY < 405){
      textSize(100);
      fill(255,255,0);
      text("start game",width/2,height/2 +100);
    } else{
      textSize(100);
      fill(0,0,50);
      text("start game",width/2,height/2 +100);
    }
  } else{
    textSize(100);
    fill(0,0,50);
    text("start game",width/2,height/2 +100);
  }
}


//arrow keys move left and right


void allmove(){
    if(stuntime < 10){
    stunmove();
    stuntime = stuntime + 1;
  } else if(stuntime >= 10){
    move();
  }
}
void move(){
  if(rightpress == false && leftpress == false);
    if (facing == false){
      image(idleright,jaykayX,450,150,150);
    } else if(facing == true){
      image(idleleft,jaykayX,450,150,150);
    }
  if (keyPressed) {
    jaykayX = constrain(jaykayX,0,850);
    if(key == CODED){
      if(rightpress == true){
        facing = false;
        image(walkingright,jaykayX,450,150,150);
        jaykayX = jaykayX + 3;
        if(leftpress == true && rightpress == true){
          if(lastpress == true){
            image(walkingleft,jaykayX,450,150,150);
            jaykayX = jaykayX - 3;
          } 
        }  
      }
       if(leftpress == true){
         facing = true;
         image(walkingleft,jaykayX,450,150,150);
        jaykayX = jaykayX - 3;
        if(leftpress == true && rightpress == true){
          if(lastpress == false){
            image(walkingright,jaykayX,450,150,150);
            jaykayX = jaykayX + 3;
          }  
        }  
      } 
    }
  }
}

//moving after you get hit
void stunmove(){
  if(rightpress == false && leftpress == false);
    if (facing == false){
      image(owright,jaykayX,450,150,150);
    } else if(facing == true){
      image(owleft,jaykayX,450,150,150);
    }
  if (keyPressed) {
    jaykayX = constrain(jaykayX,0,850);
    if(key == CODED){
      if(rightpress == true){
        facing = false;
        image(owright,jaykayX,450,150,150);
        jaykayX = jaykayX + 3;
        if(leftpress == true && rightpress == true){
          if(lastpress == true){
            image(owleft,jaykayX,450,150,150);
            jaykayX = jaykayX - 3;
          } 
        }  
      }
       if(leftpress == true){
         facing = true;
         image(owleft,jaykayX,450,150,150);
        jaykayX = jaykayX - 3;
        if(leftpress == true && rightpress == true){
          if(lastpress == false){
            image(owright,jaykayX,450,150,150);
            jaykayX = jaykayX + 3;
          }  
        }  
      } 
    }
  }
}
//remember the last key and current keys pressed
void keyPressed(){
  if(keyCode == LEFT){
    leftpress = true;
    lastpress = true;
  }
  if(keyCode == RIGHT){
    rightpress = true;
    lastpress = false;
  }
}

void keyReleased(){
  if(keyCode == LEFT){
    leftpress = false;
  }
  if(keyCode == RIGHT){
    rightpress = false;
  }
}


void mousePressed(){
  if(titlescreen == true){
    if(mouseX > 250 && mouseX < 750){
      if (mouseY > 335 && mouseY < 405){
        
        titlescreen = false;
      }
    }
  } else if (titlescreen == false && game == 0){
    if(mouseX > 75 && mouseX < 325){
      if(mouseY > 225 && mouseY < 525){
        game = 1;
        hearts = 3;
      }
    } else if(mouseX > 375 && mouseX < 625){
      if(mouseY > 275 && mouseY < 480){
        game = 2;
        hearts = 1;
      }
    } else if(mouseX > 675 && mouseX < 925){
      if(mouseY > 275 && mouseY < 480){
        game = 3;
      }
    }
  }
}



//all the couches oh my god
void allcouch(){
  if(start == true){
    couchX = 0;
    couchY = 700;
    couchX2 = 0;
    couchY2 = 700;
    couchX3 = 0;
    couchY3 = 700;
    couchX4 = 0;
    couchY4 = 700;
    couchX5 = 0;
    couchY5 = 700;
    couchX6 = 0;
    couchY6 = 700;
    couchX7 = 0;
    couchY7 = 700;
    couchX8 = 0;
    couchY8 = 700;
    couchX9 = 0;
    couchY9 = 700;
    couchX10 = 0;
    couchY10 = 700;
    couchX11 = 0;
    couchY11 = 700;
    couchX12 = 0;
    couchY12 = 700;
    couchX13 = 0;
    couchY13 = 700;
    couchX14 = 0;
    couchY14 = 700;
    couchX15 = 0;
    couchY15 = 700;
    couchX16 = 0;
    couchY16 = 700;
    couchX17 = 0;
    couchY17 = 700;
    couchX18 = 0;
    couchY18 = 700;
    couchX19 = 0;
    couchY19 = 700;
    couchX20 = 0;
    couchY20 = 700;
    couchX21 = 0;
    couchY21 = 700;
    couchX22 = 0;
    couchY22 = 700;
    couchX23 = 0;
    couchY23 = 700;
    couchX24 = 0;
    couchY24 = 700;
    couchX25 = 0;
    couchY25 = 700;
    couchX26 = 0;
    couchY26 = 700;
    couchX27 = 0;
    couchY27 = 700;
    couchX28 = 0;
    couchY28 = 700;
    couchX29 = 0;
    couchY29 = 700;
    couchX30 = 0;
    couchY30 = 700;
    start = false;
  }
  couchfall();
  couchfall2();
  couchfall3();
  couchfall4();
  couchfall5();
  couchfall6();
  couchfall7();
  couchfall8();
  couchfall9();
  couchfall10();
  couchfall11();
  couchfall12();
  couchfall13();
  couchfall14();
  couchfall15();
  couchfall16();
  couchfall17();
  couchfall18();
  couchfall19();
  couchfall20();
  couchfall21();
  couchfall22();
  couchfall23();
  couchfall24();
  couchfall25();
  //couchfall26();
  //couchfall27();
  //couchfall28();
  //couchfall29();
  //couchfall30();
}
void couchfall(){


  if(couchY > height + 50){
    couchX = random(25,975);
    couchY = random(-1000,-50);
   
  }  
  image(couch,couchX,couchY,50,50);
  couchY = couchY + 2;
  if(couchX > jaykayX -15 && couchX < jaykayX +115){
    if(couchY > 420 && couchY < 570){
      
      hearts = hearts - 1;
      couchX = random(25,975);
      couchY = random(-1000,-50);
      stuntime = -50;
    }
  }
}

void couchfall2(){


  if(couchY2 > height + 50){
    couchX2 = random(25,975);
    couchY2 = random(-1000,-50);
    
  }  
  image(couch,couchX2,couchY2,50,50);
  couchY2 = couchY2 + 2;
  if(couchX2 > jaykayX -15 && couchX2 < jaykayX +115){
    if(couchY2 > 420 && couchY2 < 570){
 
      hearts = hearts - 1;
      couchX2 = random(25,975);
      couchY2 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}


void couchfall3(){


  if(couchY3 > height + 50){
    couchX3 = random(25,975);
    couchY3 = random(-1000,-50);

  }  
  image(couch,couchX3,couchY3,50,50);
  couchY3 = couchY3 + 2;
  if(couchX3 > jaykayX -15 && couchX3 < jaykayX +115){
    if(couchY3 > 420 && couchY3 < 570){
 
      hearts = hearts - 1;
      couchX3 = random(25,975);
      couchY3 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall4(){


  if(couchY4 > height + 50){
    couchX3 = random(25,975);
    couchY3 = random(-1000,-50);

  }  
  image(couch,couchX4,couchY4,50,50);
  couchY4 = couchY4 + 2;
  if(couchX4 > jaykayX -15 && couchX3 < jaykayX +115){
    if(couchY4 > 420 && couchY4 < 570){
 
      hearts = hearts - 1;
      couchX4 = random(25,975);
      couchY4 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall5(){


  if(couchY5 > height + 50){
    couchX5 = random(25,975);
    couchY5 = random(-1000,-50);

  }  
  image(couch,couchX5,couchY5,50,50);
  couchY5 = couchY5 + 2;
  if(couchX5 > jaykayX -15 && couchX5 < jaykayX +115){
    if(couchY5 > 420 && couchY5 < 570){
 
      hearts = hearts - 1;
      couchX5 = random(25,975);
      couchY5 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall6(){


  if(couchY6 > height + 50){
    couchX6 = random(25,975);
    couchY6 = random(-1000,-50);

  }  
  image(couch,couchX6,couchY6,50,50);
  couchY6 = couchY6 + 2;
  if(couchX6 > jaykayX -15 && couchX6 < jaykayX +115){
    if(couchY6 > 420 && couchY6 < 570){
 
      hearts = hearts - 1;
      couchX6 = random(25,975);
      couchY6 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall7(){


  if(couchY7 > height + 50){
    couchX7 = random(25,975);
    couchY7 = random(-1000,-50);

  }  
  image(couch,couchX7,couchY7,50,50);
  couchY7 = couchY7 + 2;
  if(couchX7 > jaykayX -15 && couchX7 < jaykayX +115){
    if(couchY7 > 420 && couchY7 < 570){
 
      hearts = hearts - 1;
      couchX7 = random(25,975);
      couchY7 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall8(){


  if(couchY8 > height + 50){
    couchX8 = random(25,975);
    couchY8 = random(-1000,-50);

  }  
  image(couch,couchX8,couchY8,50,50);
  couchY8 = couchY8 + 2;
  if(couchX8 > jaykayX -15 && couchX8 < jaykayX +115){
    if(couchY8 > 420 && couchY8 < 570){
 
      hearts = hearts - 1;
      couchX8 = random(25,975);
      couchY8 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall9(){


  if(couchY9 > height + 50){
    couchX9 = random(25,975);
    couchY9 = random(-1000,-50);

  }  
  image(couch,couchX9,couchY9,50,50);
  couchY9 = couchY9 + 2;
  if(couchX9 > jaykayX -15 && couchX9 < jaykayX +115){
    if(couchY9 > 420 && couchY9 < 570){
 
      hearts = hearts - 1;
      couchX9 = random(25,975);
      couchY9 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall10(){


  if(couchY10 > height + 50){
    couchX10 = random(25,975);
    couchY10 = random(-1000,-50);

  }  
  image(couch,couchX10,couchY10,50,50);
  couchY10 = couchY10 + 2;
  if(couchX10 > jaykayX -15 && couchX10 < jaykayX +115){
    if(couchY10 > 420 && couchY10 < 570){
 
      hearts = hearts - 1;
      couchX10 = random(25,975);
      couchY10 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall11(){


  if(couchY11 > height + 50){
    couchX11 = random(25,975);
    couchY11 = random(-1000,-50);

  }  
  image(couch,couchX11,couchY11,50,50);
  couchY11 = couchY11 + 2;
  if(couchX11 > jaykayX -15 && couchX11 < jaykayX +115){
    if(couchY11 > 420 && couchY11 < 570){
 
      hearts = hearts - 1;
      couchX11 = random(25,975);
      couchY11 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall12(){


  if(couchY12 > height + 50){
    couchX12 = random(25,975);
    couchY12 = random(-1000,-50);

  }  
  image(couch,couchX12,couchY12,50,50);
  couchY12 = couchY12 + 2;
  if(couchX12 > jaykayX -15 && couchX12 < jaykayX +115){
    if(couchY12 > 420 && couchY12 < 570){
 
      hearts = hearts - 1;
      couchX12 = random(25,975);
      couchY12 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall13(){


  if(couchY13 > height + 50){
    couchX13 = random(25,975);
    couchY13 = random(-1000,-50);

  }  
  image(couch,couchX13,couchY13,50,50);
  couchY13 = couchY13 + 2;
  if(couchX13 > jaykayX -15 && couchX13 < jaykayX +115){
    if(couchY13 > 420 && couchY13 < 570){
 
      hearts = hearts - 1;
      couchX13 = random(25,975);
      couchY13 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall14(){


  if(couchY14 > height + 50){
    couchX14 = random(25,975);
    couchY14 = random(-1000,-50);

  }  
  image(couch,couchX14,couchY14,50,50);
  couchY14 = couchY14 + 2;
  if(couchX14 > jaykayX -15 && couchX14 < jaykayX +115){
    if(couchY14 > 420 && couchY14 < 570){
 
      hearts = hearts - 1;
      couchX14 = random(25,975);
      couchY14 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall15(){


  if(couchY15 > height + 50){
    couchX15 = random(25,975);
    couchY15 = random(-1000,-50);

  }  
  image(couch,couchX15,couchY15,50,50);
  couchY15 = couchY15 + 2;
  if(couchX15 > jaykayX -15 && couchX15 < jaykayX +115){
    if(couchY15 > 420 && couchY15 < 570){
 
      hearts = hearts - 1;
      couchX15 = random(25,975);
      couchY15 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall16(){


  if(couchY16 > height + 50){
    couchX16 = random(25,975);
    couchY16 = random(-1000,-50);

  }  
  image(couch,couchX16,couchY16,50,50);
  couchY16 = couchY16 + 2;
  if(couchX16 > jaykayX -15 && couchX16 < jaykayX +115){
    if(couchY16 > 420 && couchY16 < 570){
 
      hearts = hearts - 1;
      couchX16 = random(25,975);
      couchY16 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall17(){


  if(couchY17 > height + 50){
    couchX17 = random(25,975);
    couchY17 = random(-1000,-50);

  }  
  image(couch,couchX17,couchY17,50,50);
  couchY17 = couchY17 + 2;
  if(couchX17 > jaykayX -15 && couchX17 < jaykayX +115){
    if(couchY17 > 420 && couchY17 < 570){
 
      hearts = hearts - 1;
      couchX17 = random(25,975);
      couchY17 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall18(){


  if(couchY18 > height + 50){
    couchX18 = random(25,975);
    couchY18 = random(-1000,-50);

  }  
  image(couch,couchX18,couchY18,50,50);
  couchY18 = couchY18 + 2;
  if(couchX18 > jaykayX -15 && couchX18 < jaykayX +115){
    if(couchY18 > 420 && couchY18 < 570){
 
      hearts = hearts - 1;
      couchX18 = random(25,975);
      couchY18 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall19(){


  if(couchY19 > height + 50){
    couchX19 = random(25,975);
    couchY19 = random(-1000,-50);

  }  
  image(couch,couchX19,couchY19,50,50);
  couchY19 = couchY19 + 2;
  if(couchX19 > jaykayX -15 && couchX19 < jaykayX +115){
    if(couchY19 > 420 && couchY19 < 570){
 
      hearts = hearts - 1;
      couchX19 = random(25,975);
      couchY19 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall20(){


  if(couchY20 > height + 50){
    couchX20 = random(25,975);
    couchY20 = random(-1000,-50);

  }  
  image(couch,couchX20,couchY20,50,50);
  couchY20 = couchY20 + 2;
  if(couchX20 > jaykayX -15 && couchX20 < jaykayX +115){
    if(couchY20 > 420 && couchY20 < 570){
 
      hearts = hearts - 1;
      couchX20 = random(25,975);
      couchY20 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall21(){


  if(couchY21 > height + 50){
    couchX21 = random(25,975);
    couchY21 = random(-1000,-50);

  }  
  image(couch,couchX21,couchY21,50,50);
  couchY21 = couchY21 + 2;
  if(couchX21 > jaykayX -15 && couchX21 < jaykayX +115){
    if(couchY21 > 420 && couchY21 < 570){
 
      hearts = hearts - 1;
      couchX21 = random(25,975);
      couchY21 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall22(){


  if(couchY22 > height + 50){
    couchX22 = random(25,975);
    couchY22 = random(-1000,-50);

  }  
  image(couch,couchX22,couchY22,50,50);
  couchY22 = couchY22 + 2;
  if(couchX22 > jaykayX -15 && couchX22 < jaykayX +115){
    if(couchY22 > 420 && couchY22 < 570){
 
      hearts = hearts - 1;
      couchX22 = random(25,975);
      couchY22 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall23(){


  if(couchY23 > height + 50){
    couchX23 = random(25,975);
    couchY23 = random(-1000,-50);

  }  
  image(couch,couchX23,couchY23,50,50);
  couchY23 = couchY23 + 2;
  if(couchX23 > jaykayX -15 && couchX23 < jaykayX +115){
    if(couchY23 > 420 && couchY23 < 570){
 
      hearts = hearts - 1;
      couchX23 = random(25,975);
      couchY23 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall24(){


  if(couchY24 > height + 50){
    couchX24 = random(25,975);
    couchY24 = random(-1000,-50);

  }  
  image(couch,couchX24,couchY24,50,50);
  couchY24 = couchY24 + 2;
  if(couchX24 > jaykayX -15 && couchX24 < jaykayX +115){
    if(couchY24 > 420 && couchY24 < 570){
 
      hearts = hearts - 1;
      couchX24 = random(25,975);
      couchY24 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall25(){


  if(couchY25 > height + 50){
    couchX25 = random(25,975);
    couchY25 = random(-1000,-50);

  }  
  image(couch,couchX25,couchY25,50,50);
  couchY25 = couchY25 + 2;
  if(couchX25 > jaykayX -15 && couchX25 < jaykayX +115){
    if(couchY25 > 420 && couchY25 < 570){
 
      hearts = hearts - 1;
      couchX25 = random(25,975);
      couchY25 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall26(){


  if(couchY26 > height + 50){
    couchX26 = random(25,975);
    couchY26 = random(-1000,-50);

  }  
  image(couch,couchX26,couchY26,50,50);
  couchY26 = couchY26 + 2;
  if(couchX26 > jaykayX -15 && couchX26 < jaykayX +115){
    if(couchY26 > 420 && couchY26 < 570){
 
      hearts = hearts - 1;
      couchX26 = random(25,975);
      couchY26 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall27(){


  if(couchY27 > height + 50){
    couchX27 = random(25,975);
    couchY27 = random(-1000,-50);

  }  
  image(couch,couchX27,couchY27,50,50);
  couchY27 = couchY27 + 2;
  if(couchX27 > jaykayX -15 && couchX27 < jaykayX +115){
    if(couchY27 > 420 && couchY27 < 570){
 
      hearts = hearts - 1;
      couchX27 = random(25,975);
      couchY27 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall28(){


  if(couchY28 > height + 50){
    couchX28 = random(25,975);
    couchY28 = random(-1000,-50);

  }  
  image(couch,couchX28,couchY28,50,50);
  couchY28 = couchY28 + 2;
  if(couchX28 > jaykayX -15 && couchX28 < jaykayX +115){
    if(couchY28 > 420 && couchY28 < 570){
 
      hearts = hearts - 1;
      couchX28 = random(25,975);
      couchY28 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall29(){


  if(couchY29 > height + 50){
    couchX29 = random(25,975);
    couchY29 = random(-1000,-50);

  }  
  image(couch,couchX29,couchY29,50,50);
  couchY29 = couchY29 + 2;
  if(couchX29 > jaykayX -15 && couchX29 < jaykayX +115){
    if(couchY29 > 420 && couchY29 < 570){
 
      hearts = hearts - 1;
      couchX29 = random(25,975);
      couchY29 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}

void couchfall30(){


  if(couchY30 > height + 50){
    couchX30 = random(25,975);
    couchY30 = random(-1000,-50);

  }  
  image(couch,couchX30,couchY30,50,50);
  couchY30 = couchY30 + 2;
  if(couchX30 > jaykayX -15 && couchX30 < jaykayX +115){
    if(couchY30 > 420 && couchY30 < 570){
 
      hearts = hearts - 1;
      couchX30 = random(25,975);
      couchY30 = random(-1000,-50);     
      stuntime = -50;
    }
  }
}