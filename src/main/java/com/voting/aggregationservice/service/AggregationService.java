package com.voting.aggregationservice.service;

import com.voting.aggregationservice.dto.ResultDto;
import com.voting.aggregationservice.dto.UpdateResultRequest;
import com.voting.aggregationservice.model.PollResult;
import com.voting.aggregationservice.repository.PollResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AggregationService {

    @Autowired
    private PollResultRepository pollResultRepository;

    public ResultDto updateResult(UpdateResultRequest request) {
        // Find or create the result row for this poll + option
        Optional<PollResult> existing = pollResultRepository
                .findByPollIdAndOption(request.getPollId(), request.getOption());

        if (existing.isPresent()) {
            PollResult result = existing.get();
            result.setCount(result.getCount() + 1);
            pollResultRepository.save(result);
        } else {
            PollResult newResult = new PollResult();
            newResult.setPollId(request.getPollId());
            newResult.setOption(request.getOption());
            newResult.setCount(1);
            pollResultRepository.save(newResult);
        }

        return getResults(request.getPollId());
    }

    public ResultDto getResults(Long pollId) {
        List<PollResult> results = pollResultRepository.findByPollId(pollId);

        Map<String, Integer> resultMap = new HashMap<>();
        int total = 0;

        for (PollResult r : results) {
            resultMap.put(r.getOption(), r.getCount());
            total += r.getCount();
        }

        ResultDto dto = new ResultDto();
        dto.setPollId(pollId);
        dto.setTotalVotes(total);
        dto.setResults(resultMap);
        return dto;
    }

    public List<ResultDto> getAllResults() {
        // Group by pollId and return results for each poll
        List<Long> pollIds = pollResultRepository.findAll().stream()
                .map(PollResult::getPollId)
                .distinct()
                .collect(Collectors.toList());

        return pollIds.stream()
                .map(this::getResults)
                .collect(Collectors.toList());
    }

    // Called by reconciliation — overwrites counts with correct values
    public void reconcile(Long pollId, Map<String, Integer> correctCounts) {
        for (Map.Entry<String, Integer> entry : correctCounts.entrySet()) {
            Optional<PollResult> existing = pollResultRepository
                    .findByPollIdAndOption(pollId, entry.getKey());

            if (existing.isPresent()) {
                PollResult result = existing.get();
                result.setCount(entry.getValue());
                pollResultRepository.save(result);
            } else {
                PollResult newResult = new PollResult();
                newResult.setPollId(pollId);
                newResult.setOption(entry.getKey());
                newResult.setCount(entry.getValue());
                pollResultRepository.save(newResult);
            }
        }
    }
}
