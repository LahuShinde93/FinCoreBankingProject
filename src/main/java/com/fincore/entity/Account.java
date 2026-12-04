package com.fincore.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "accounts")
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long accountId;
	@Column(unique = true, nullable = false)
	private String accountNumber;
	private String accountType;
	@NotNull
	@Column(nullable = false)
	private BigDecimal balance = BigDecimal.ZERO;
	@Column(nullable = false, length = 20)
	private String currency = "INR";
	@Column(nullable = false, length = 20)
	private String status = "ACTIVE";
	
	@CreationTimestamp
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private LocalDateTime openedAt;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;

}
