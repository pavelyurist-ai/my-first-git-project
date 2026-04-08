public class Dragon {
    private String name;
    private int tooth;

    public Dragon(String name, int tooth) {
        this.name = name;
        this.tooth = tooth;
    }

    public String getName() {
        return name;
    }

    public int getTooth() {
        return tooth;
    }

    public void fire(Dragon d) {
        if (d != null) {
            System.out.println("Dragon " + this.name +
                    " hits dragon " + d.getName() + " by fire");
        }
    }
}

