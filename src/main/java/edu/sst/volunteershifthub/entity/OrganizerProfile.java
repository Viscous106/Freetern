package edu.sst.volunteershifthub.entity;

    import com.fasterxml.jackson.annotation.JsonIgnore;
    import jakarta.persistence.*;

    import java.time.LocalDateTime;
    import java.util.ArrayList;
    import java.util.List;

    @Entity
    @Table(name = "organizer_profiles")
    public class OrganizerProfile {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "organization_name", nullable = false)
        private String organizationName;

        @Column(name = "email", nullable = false, unique = true)
        private String email;

        @Column(name = "mission", nullable = false, length = 2000)
        private String mission;

        @ElementCollection
        @CollectionTable(
                name = "organizer_profile_causes",
                joinColumns = @JoinColumn(name = "organizer_profile_id")
        )
        @Column(name = "cause", nullable = false)
        private List<String> causes = new ArrayList<>();

        @OneToMany(mappedBy = "owner", fetch = FetchType.LAZY)
        @JsonIgnore
        private List<VolunteerShift> shifts = new ArrayList<>();

        @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;

        @Column(name = "updated_at", nullable = false)
        private LocalDateTime updatedAt;

        public OrganizerProfile() {
        }

        @PrePersist
        protected void onCreate() {
            this.createdAt = LocalDateTime.now();
            this.updatedAt = LocalDateTime.now();
        }

        @PreUpdate
        protected void onUpdate() {
            this.updatedAt = LocalDateTime.now();
        }

        public Long getId() {
            return id;
        }

        public String getOrganizationName() {
            return organizationName;
        }

        public void setOrganizationName(String organizationName) {
            this.organizationName = organizationName;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getMission() {
            return mission;
        }

        public void setMission(String mission) {
            this.mission = mission;
        }

        public List<String> getCauses() {
            return causes;
        }

        public void setCauses(List<String> causes) {
            this.causes = causes != null ? new ArrayList<>(causes) : new ArrayList<>();
        }

        public List<VolunteerShift> getShifts() {
            return shifts;
        }

        public void setShifts(List<VolunteerShift> shifts) {
            this.shifts = shifts != null ? shifts : new ArrayList<>();
        }

        public LocalDateTime getCreatedAt() {
            return createdAt;
        }

        public LocalDateTime getUpdatedAt() {
            return updatedAt;
        }
}
