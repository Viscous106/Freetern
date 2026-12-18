package edu.sst.volunteershifthub.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "volunteer_shifts")
public class VolunteerShift {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "title", nullable = false)
	private String title;

	@Column(name = "description", nullable = false, length = 2000)
	private String description;

	@ElementCollection
	@CollectionTable(name = "volunteer_shift_tags", joinColumns = @JoinColumn(name = "volunteer_shift_id"))
	@Column(name = "tag", nullable = false)
	private List<String> causeTags = new ArrayList<>();

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "owner_id", nullable = false)
	private OrganizerProfile owner;

	@Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;

	@Column(name = "updated_at", nullable = false)
	private LocalDateTime updatedAt;

	public VolunteerShift() {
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

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<String> getCauseTags() {
		return causeTags;
	}

	public void setCauseTags(List<String> causeTags) {
		this.causeTags = causeTags != null ? new ArrayList<>(causeTags) : new ArrayList<>();
	}

	public OrganizerProfile getOwner() {
		return owner;
	}

	public void setOwner(OrganizerProfile owner) {
		this.owner = owner;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
}
