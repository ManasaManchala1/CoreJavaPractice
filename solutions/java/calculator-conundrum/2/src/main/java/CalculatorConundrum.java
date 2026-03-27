class CalculatorConundrum {
    public String calculate(int operand1, int operand2, String operation) {
        if(operation==null){
            throw new IllegalArgumentException("Operation cannot be null");
        }
        if(operation.isEmpty()){
            throw new IllegalArgumentException("Operation cannot be empty");
        }
        if(!operation.equals("+") && !operation.equals("*") && !operation.equals("/")){
            throw new IllegalOperationException("Operation \'"+operation+"\' does not exist");
        }
        String expression=operand1+" "+operation+" "+operand2+" "+"="+" ";
        switch(operation){
            case "+":
                return expression+(operand1+operand2);
            case "*":
                return expression+(operand1*operand2);
            case "/":
                    try{
                        return expression+(operand1/operand2);
                    }catch(ArithmeticException e){
                        throw new IllegalOperationException("Division by zero is not allowed", e);
                    }       
        }
        return "Unexpected operation";
        
    }
}
