package uce.edu.web.api.matricula.application.representation;

public class LinkDto {

    public String href; //url
    public String rel; //nombre de la url

    public LinkDto() {
        
    }

    public LinkDto(String href, String rel) {
        this.href = href;
        this.rel = rel;
    }
}
