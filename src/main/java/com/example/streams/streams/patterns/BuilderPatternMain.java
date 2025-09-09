package com.example.streams.streams.patterns;
 class BuilderPattern {
    private String name;
    private double age;

    private BuilderPattern(String name,double age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "BuilderPattern{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public static class Builder{
        private String name;
        private double age;

        public Builder setName(String name){
            this.name=name;
            return this;
        }
        public Builder setAge(double age){
            this.age=age;
            return this;
        }
        public BuilderPattern build(){
            return new BuilderPattern(name,age);
        }
    }
}
public class BuilderPatternMain {
    public static void main(String[] args) {
        BuilderPattern result=new BuilderPattern.Builder().setName("John").setAge(25).build();
        System.out.println(result);
    }
}
