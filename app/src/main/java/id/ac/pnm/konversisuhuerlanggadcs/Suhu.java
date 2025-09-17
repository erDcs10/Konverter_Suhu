package id.ac.pnm.konversisuhuerlanggadcs;

public class Suhu {

    public Double convertCelcius2Fahrenheit(Double inputTemperature){
        //F = (9/5 × °C) + 32
        if(inputTemperature != null){
            double result = (inputTemperature * 9/5) + 32;
            return result;
        }
        else {
            return 0.0;
        }
    }
}
