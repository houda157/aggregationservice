package com.voting.aggregationservice.repository;

import com.voting.aggregationservice.model.PollResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PollResultRepository extends JpaRepository<PollResult, Long> {
    List<PollResult> findByPollId(Long pollId);
    Optional<PollResult> findByPollIdAndOption(Long pollId, String option);
}
