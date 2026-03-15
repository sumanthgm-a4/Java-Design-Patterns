public class User {

    private String name;
    private Integer age;
    private Float salary;

    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.salary = builder.salary;
    }

    public static Builder builder() {
        return new Builder();
    }

    static class Builder {
        private String name;
        private Integer age;
        private Float salary;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder age(Integer age) {
            this.age = age;
            return this;
        }

        public Builder salary(Float salary) {
            this.salary = salary;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }

    @Override
    public String toString() {
        return "User [name=" + name + ", age=" + age + ", salary=" + salary + "]";
    }
}
