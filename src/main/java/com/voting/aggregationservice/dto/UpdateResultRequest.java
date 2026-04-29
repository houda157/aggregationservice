package com.voting.aggregationservice.dto;

public class UpdateResultRequest {
    private Long pollId;
    private String option;

    public Long getPollId() { return pollId; }
    public void setPollId(Long pollId) { this.pollId = pollId; }
    public String getOption() { return option; }
    public void setOption(String option) { this.option = option; }
}
