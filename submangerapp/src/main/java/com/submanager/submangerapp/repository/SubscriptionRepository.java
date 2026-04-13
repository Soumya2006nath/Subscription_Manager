package com.submanager.submangerapp.repository;

import com.submanager.submangerapp.entity.Subscription;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    @Query("SELECT s FROM Subscription s WHERE s.nextBillingDate BETWEEN :today AND :futureDate")
    List<Subscription> findUpcomingSubscriptions(LocalDate today, LocalDate futureDate);
}