/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.entity;

/**
 *
 * @author 6a3fs
 */
public class User {
    private String Username;
    private String Password;
    private boolean Enabled;
    private String Fullname;
    private String Photo;
    private boolean Manager;

    public User() {
    }
    
    // Constructor đầy đủ dùng trong builder
    public User(String Username, String Password, boolean Enabled, String Fullname, String Photo, boolean Manager) {
        this.Username = Username;
        this.Password = Password;
        this.Enabled = Enabled;
        this.Fullname = Fullname;
        this.Photo = (Photo != null) ? Photo : "photo.png";
        this.Manager = Manager;
    }

    // Getters và Setters
    public String getUsername() {
        return Username;
    }

    public void setUsername(String Username) {
        this.Username = Username;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public boolean isEnabled() {
        return Enabled;
    }

    public void setEnabled(boolean Enabled) {
        this.Enabled = Enabled;
    }

    public String getFullname() {
        return Fullname;
    }

    public void setFullname(String Fullname) {
        this.Fullname = Fullname;
    }

    public String getPhoto() {
        return Photo;
    }

    public void setPhoto(String Photo) {
        this.Photo = Photo;
    }

    public boolean isManager() {
        return Manager;
    }

    public void setManager(boolean Manager) {
        this.Manager = Manager;
    }

    // Builder class
    public static class Builder {
        private String Username;
        private String Password;
        private boolean Enabled;
        private String Fullname;
        private String Photo = "photo.png";
        private boolean Manager;

        public Builder Username(String Username) {
            this.Username = Username;
            return this;
        }

        public Builder Password(String Password) {
            this.Password = Password;
            return this;
        }

        public Builder Enabled(boolean Enabled) {
            this.Enabled = Enabled;
            return this;
        }

        public Builder Fullname(String Fullname) {
            this.Fullname = Fullname;
            return this;
        }

        public Builder Photo(String Photo) {
            this.Photo = Photo;
            return this;
        }

        public Builder Manager(boolean Manager) {
            this.Manager = Manager;
            return this;
        }

        public User build() {
            return new User(Username, Password, Enabled, Fullname, Photo, Manager);
        }
    }

    // Static method gọi builder
    public static Builder builder() {
        return new Builder();
    }
}
