package simplelearn.NestedInterface;

import java.util.*;
import simplelearn.NestedInterface.InterfaceOuter.InterfaceInner;

public class NestedIF implements InterfaceInner {

    @Override
    public void InnerMethord() {
        // Find first 15 prime numbers
        int iteration;
        int num = 0, x = 1, y;
        while (num<15) { 
            y = 1;
            iteration = 0;
            while(y<=x){
                if(x % y == 0){
                    iteration++;
                }
                y++;
            }
            if (iteration == 2) {
                System.out.println("%d ",x);
                num++;
            }
            x++;
        }
    }


    public static void main(String[] args) {
        NestedIF obj = new NestedIF();
        obj.InnerMethord();
    }
}