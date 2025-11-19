package sebicu14.tennis_tournament.Model;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
@Table(name = "tournament")
public class Tournament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String country;


    @Transient
    private String slug;

    public String setSlug()
    {
        return name != null ? name.toLowerCase().replace(" ", "-") : null;
    }

    public void setName(String name) {
        this.name = name;
        this.slug = name.toLowerCase().replace(" ", "-");
    }

    public String getName() {
        this.slug = this.name.toLowerCase().replace(" ", "-");
        return name;
    }

    public static String convertSlugToName(String slug) {
        if (slug == null) return null;

        String[] words = slug.split("-");
        StringBuilder nameBuilder = new StringBuilder();

        for (String word : words) {
            if (word.equalsIgnoreCase("us")) {
                nameBuilder.append("US");
            } else {
                nameBuilder.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1) {
                    nameBuilder.append(word.substring(1));
                }
            }
            nameBuilder.append(" ");
        }

        return nameBuilder.toString().trim();
    }


}
