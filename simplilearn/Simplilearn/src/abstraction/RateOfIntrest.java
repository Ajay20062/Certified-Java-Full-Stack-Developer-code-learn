package abstraction;

abstract class Loan{
    abstract int Interest();
}

class AB extends Loan{
    int Interest(){
        return 10;
    }
}

class BOB extends Loan{
    int Interest(){
        return 15;
    }
}

class IDBC extends Loan{
    int Interest(){
        return 5;
    }
}



public class RateOfIntrest {
    public static void main(String[] args) {
        
        Loan loan;
        loan = new AB();
        
    }
}
