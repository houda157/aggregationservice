-- Poll 1 results (must match the votes above)
INSERT INTO poll_results (poll_id, option, count, last_updated) VALUES (1, 'Python', 1, NOW());
INSERT INTO poll_results (poll_id, option, count, last_updated) VALUES (1, 'Java', 1, NOW());
INSERT INTO poll_results (poll_id, option, count, last_updated) VALUES (1, 'JavaScript', 0, NOW());

-- Poll 2 results
INSERT INTO poll_results (poll_id, option, count, last_updated) VALUES (2, 'IntelliJ IDEA', 1, NOW());
INSERT INTO poll_results (poll_id, option, count, last_updated) VALUES (2, 'VS Code', 0, NOW());
INSERT INTO poll_results (poll_id, option, count, last_updated) VALUES (2, 'Eclipse', 0, NOW());
