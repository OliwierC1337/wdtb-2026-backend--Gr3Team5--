-- Dodatkowe powiadomienia tylko dla testu P1 (data.sql zostaje bez zmian).
-- Dwa kolejne dla płynu do szyb (product_id = 3) i jedno dla szamponu, które nie powinno trafić do wyniku.
INSERT INTO notifications (product_id, usage_id, type, message, is_sent, created_at, sent_at)
VALUES
    (3, NULL, 'INFO', 'Zamówiono płyn do szyb.', TRUE, '2026-10-25 08:00:00', '2026-10-25 08:00:05'),
    (3, NULL, 'ALERT', 'Płyn do szyb poniżej progu minimalnego.', FALSE, '2026-10-25 09:00:00', NULL),
    (1, NULL, 'INFO', 'Dostawa szamponu samochodowego.', TRUE, '2026-10-25 10:00:00', '2026-10-25 10:00:05');
