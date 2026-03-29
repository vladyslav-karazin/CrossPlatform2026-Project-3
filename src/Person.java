class Person {
    String name;
    String gender;
    int count;
    int rank;

    public Person(String name, String gender, int count, int rank){
        this.name = name;
        this.gender = gender;
        this.count = count;
        this.rank = rank;
    }

    public int getRank() {
        return rank;
    }
}