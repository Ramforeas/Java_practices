package main.prac_2.number_1;

class Author {
    private String name;
    private String email;
    private char gender;

    public Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public char getGender() {
        return gender;
    }

    @Override
    public String toString() {
        return String.format("Name - %s\nEmail - %s\nGender - %c",
                this.name, this.email, this.gender);
    }
}

public class TestAuthor {
    public static void main(String[] args) {
        Author author = new Author("Roman", "nekrom@gmail.com", 'M');
        System.out.println(author);
    }
}
