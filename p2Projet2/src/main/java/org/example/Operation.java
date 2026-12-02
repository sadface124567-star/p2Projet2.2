package org.example;

/**
 * Représente les trois opérations matricielles disponibles.
 * @author Dave
 */
public enum Operation {
    ADDITION , SOUSTRACTION, MULTIPLICATION;

    public boolean isSous(){
        return this == SOUSTRACTION;
    }

    public boolean isAdd(){
        return this == ADDITION;
    }

    public boolean isMulti(){
        return this == MULTIPLICATION;
    }

    @Override
    public String toString(){
        switch (this){
            case ADDITION:
                return "+";
            case SOUSTRACTION:
                return  "-";
            case MULTIPLICATION:
                return "×";
        }
        return null;
    }
}
