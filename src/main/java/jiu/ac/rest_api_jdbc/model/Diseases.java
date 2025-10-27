package jiu.ac.rest_api_jdbc.model;

public class Diseases {
    private int diseases_id;
    private String diseases_name;

    public Diseases(int diseases_id, String diseases_name) {
        this.diseases_id = diseases_id;
        this.diseases_name = diseases_name;
    }

    public Diseases() {
    }

    public int getDiseases_id() {
        return diseases_id;
    }

    public void setDiseases_id(int diseases_id) {
        this.diseases_id = diseases_id;
    }

    public String getDiseases_name() {
        return diseases_name;
    }

    public void setDiseases_name(String diseases_name) {
        this.diseases_name = diseases_name;
    }
}
