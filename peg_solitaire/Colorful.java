package peg_solitaire;

import java.awt.Color;

interface Colorful{
    static void setColor(Color c){
        throw new UnsupportedOperationException("setColor(Color c) for is not implemented");
    };
    static void resetColor(){
        throw new UnsupportedOperationException("setColor(Color c) for is not implemented");
    }
}
