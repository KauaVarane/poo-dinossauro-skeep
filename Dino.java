public class Dino {
    int energia;
    int velocidade;
    int temperatura;
    String humor;

    public void pular(){
        this.energia -= 10;
        this.velocidade -= 10;
        this.humor = "Feliz";
    }

    public void correr(){
        this.energia -= 10;
        this.velocidade -= 10;
        this.humor = "Feliz";
      
    }

    public void comer(){
        this.energia += 10;
        this.velocidade -= 10;
        this.humor = "Feliz";
    }

    public void cantar(){
        this.energia -= 10;
        this.humor = "Feliz";
        
    }

    public void tomarSol(){
        this.velocidade += 10;
        this.temperatura += 10;
        this.humor = "Feliz";
    }

    public void ficarNaSombra(){
        this.energia += 10;
        this.humor = "Triste";
        this.temperatura -= 10;
    }


    
}
