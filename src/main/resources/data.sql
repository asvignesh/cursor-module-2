INSERT INTO tasks (title, description, status, owner, priority, due_at, created_at, deleted)
VALUES
('Draft Q3 roadmap', 'One-pager for leadership', 'doing', 'maya', 'high', '2026-06-01 17:00:00', '2026-05-10 09:00:00', false),
('Migrate auth to OIDC', 'Replace legacy session store', 'new', 'arjun', 'p0', '2026-07-15 17:00:00', '2026-05-12 10:30:00', false),
('Fix N+1 in reports', 'See /api/tasks/report', 'new', 'arjun', 'med', '2026-05-30 17:00:00', '2026-05-14 11:00:00', false),
('Write onboarding doc', '', 'done', 'maya', 'low', NULL, '2026-04-02 13:00:00', false),
('Postmortem for outage', 'June 4 incident', 'doing', 'sana', 'high', '2026-06-10 17:00:00', '2026-06-05 09:00:00', false),
('Quarterly review prep', '', 'cancelled', 'sana', 'low', NULL, '2026-03-20 15:00:00', false);
