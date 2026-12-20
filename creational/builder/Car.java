package creational.builder;

public class Car {

    private final String engine;
    private final boolean sunroof;
    private final String colour;
    private final int seats;
    private final String transmission;

    private Car(CarBuilder builder) {
        this.engine = builder.engine;
        this.sunroof = builder.sunroof;
        this.colour = builder.colour;
        this.seats = builder.seats;
        this.transmission = builder.transmission;
    }

    public static class CarBuilder {

        private final String engine;
        private boolean sunroof = false; // default values
        private String colour = "white";
        private int seats = 5;
        private String transmission = "manual";

        public CarBuilder (String engine){
            if(engine==null || engine.isBlank()){
                throw new IllegalArgumentException("Engine is required");
            }
            this.engine = engine;
        }

        public CarBuilder setSunroof(boolean sunroof) {
            this.sunroof = sunroof;
            return this;
        }

        public CarBuilder setColour(String colour) {
            this.colour = colour;
            return this;
        }

        public CarBuilder setSeats(int seats) {
            this.seats = seats;
            return this;
        }

        public CarBuilder setTransmission(String transmission) {
            this.transmission = transmission;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }

    @Override
    public String toString(){
        return "Car{" +
                "engine='" + engine + '\'' +
                ", sunroof=" + sunroof +
                ", colour='" + colour + '\'' +
                ", seats=" + seats +
                ", transmission='" + transmission + '\'' +
                '}';
    }
}