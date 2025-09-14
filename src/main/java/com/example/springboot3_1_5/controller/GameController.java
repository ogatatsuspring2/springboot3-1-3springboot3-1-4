package com.example.springboot3_1_5.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.springboot3_1_5.entity.History;

@Controller
public class GameController {
  
  
  
  
  private final HttpSession session;
  
  public GameController( HttpSession session ) {
    this.session = session;
  }
  
  
  
  
  @GetMapping( "/" )
  public String index() {
    session.invalidate();
    Random rnd = new Random();
    int answer = rnd.nextInt( 100 ) + 1;
    session.setAttribute( "answer", answer );
    System.out.println( "answer=" + answer );
    return "game";
  }
  
  
  
  @PostMapping( "/challenge" )
  public String challenge( @RequestParam( "number" ) int number, Model model ) {
    
    int answer = (Integer)session.getAttribute( "answer" );
    List<History> histories = (List<History>)session.getAttribute( "histories" );
    if ( histories == null ) {
      histories = new ArrayList<>();
      session.setAttribute( "histories", histories );
    }
    
    if ( answer < number ) {
      histories.add( new History( histories.size() + 1, number, "もっと小さいです" ) );
    } else if ( answer == number ) {  
      histories.add( new History( histories.size() + 1, number, "正解です！" ) );
    } else {
      histories.add( new History( histories.size() + 1, number, "もっと大きいです" ) );
    }
    
    model.addAttribute( "histories", histories );
    
    return "game";
    
  }

  
  
}
