import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Lab 14: PostFix Calculator using Stacks");
        MyStack<Double> lineStack = new MyStack();
        String inputFile = "data.txt";
        String outputFile = "report.txt";
        String validOp = "+-*/";

        try(BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            PrintWriter report = new PrintWriter(new FileWriter(outputFile))){
            String line;
            // goes line by line in file
            while((line = reader.readLine()) != null){
                String[] tokens = line.trim().split("\\s+");
                // keep track of if error (prevents null from appending)
                boolean isBroken = false;
                
                report.print("PROCESSING POSTFIX EXPRESSION: " + line + " = ");
                
                boolean isDouble = false;
                for(int i = 0; i < tokens.length; i++){
                    String current = tokens[i];
                    // check if input is double
                    try{ //janssen-dev on stack overflow
                        Double currentDub = Double.parseDouble(current);
                        isDouble = true;
                        lineStack.push(currentDub);
                    }
                    catch(NumberFormatException e){
                        if(validOp.contains(current)){
                            // check if not enough operands
                            if(lineStack.size() < 2){
                                report.print("ERROR | Too few operands for operation.");
                                lineStack.clear();
                                isBroken = true;
                                break;
                            }
                            // operate
                            else{
                                double y = lineStack.peek();
                                lineStack.pop();
                                double x = lineStack.peek();
                                lineStack.pop();
                                switch(current){
                                    case "+":
                                        double z = x + y;
                                        lineStack.push(z);
                                        break;
                                    case "-":
                                        double bravo = x - y;
                                        lineStack.push(bravo);
                                        break;
                                    case "*":
                                        double delta = x * y;
                                        lineStack.push(delta);
                                        break;
                                    case "/":
                                        // check if divide by 0
                                        if(y == 0){
                                            report.print("ERROR | Operation will result in divide by 0.");
                                            lineStack.clear();
                                            isBroken = true;
                                            break;
                                        }
                                        else{
                                            double foxtrot = x / y;
                                            lineStack.push(foxtrot);
                                            break;
                                        }
                                }
                            }
                        }
                        else{
                            lineStack.clear();
                            report.print("ERROR | Input value not recognized.");
                            lineStack.clear();
                            isBroken = true;
                            break;
                        }
                    }
                }
                // check if >1 operand once operators run out
                if(lineStack.size() > 1){
                    report.print("ERROR | Too few operators.");
                    lineStack.clear();
                    isBroken = true;
                }
                if(isBroken == false){
                    // convert to int if not double
                    if(!isDouble) report.print(lineStack.peek().intValue());
                    else report.print(lineStack.peek());
                }
                report.println("");
                lineStack.clear();
            }
        }
        catch(IOException e){
            System.out.println("Could not write report: " + e.getMessage());
        }
        catch(Exception e){
            System.out.println("Could not write report: " + e.getMessage());
        }
    }
}