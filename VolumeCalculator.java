class VolumeCalculator {
   
    private double volume;


    public void setCubeVolume(double side) {
        volume = side * side * side;
    }

    public void setSphereVolume(double radius) {
        volume = (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    public void setCylinderVolume(double radius, double height) {
        volume = Math.PI * radius * radius * height;
    }

    // Getter
    public double getVolume() {
        return volume;
    }
}

class MainClass { 
    public static void main(String[] args) {
        VolumeCalculator calc = new VolumeCalculator();

        calc.setCubeVolume(3);
        System.out.println("Cube Volume: " + calc.getVolume());

        calc.setSphereVolume(2.5);
        System.out.println("Sphere Volume: " + calc.getVolume());

        calc.setCylinderVolume(2, 5);
        System.out.println("Cylinder Volume: " + calc.getVolume());
    }
}

