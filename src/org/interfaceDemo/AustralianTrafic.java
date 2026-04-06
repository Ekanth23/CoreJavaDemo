package org.interfaceDemo;

import org.core.ContinentalTraffic;

public class AustralianTrafic implements CentralTrafic, ContinentalTraffic {

    public static void main(String[] args) {
        CentralTrafic ct = new AustralianTrafic();
        ct.greenGo();
        ct.redStop();
        ct.yellowWait();
        //walkonsymbal() method is specific to AustralianTrafic class,
        // so we need to create an object of AustralianTrafic class to call it
            AustralianTrafic at = new AustralianTrafic();
            at.walkonsymbol();

            ContinentalTraffic ct1 = new AustralianTrafic();
            ct1.trainingSymbols();
    }
    @Override
    public void greenGo() {

        System.out.println("Green light implementation");

    }

    @Override
    public void redStop() {
        System.out.println("Red light implementation");

    }

    @Override
    public void yellowWait() {
        System.out.println("Yellow light implementation");

    }

    public void walkonsymbol()
    {
        System.out.println("Walk on symbol implementation");
    }


    @Override
    public void trainingSymbols() {
        System.out.println("Training symbols implementation");

    }
}
