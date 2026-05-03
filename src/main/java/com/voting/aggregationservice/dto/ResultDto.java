package com.voting.aggregationservice.dto;

import java.util.Map;

public class ResultDto {
    private Long pollId;
    private int totalVotes;
    private Map<String, Integer> results;

    public Long getPollId() { return pollId; }
    public void setPollId(Long pollId) { this.pollId = pollId; }
    public int getTotalVotes() { return totalVotes; }
    public void setTotalVotes(int totalVotes) { this.totalVotes = totalVotes; }
    public Map<String, Integer> getResults() { return results; }
    public void setResults(Map<String, Integer> results) { this.results = results; }
}
