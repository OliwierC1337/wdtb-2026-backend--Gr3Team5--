-- Dodatkowe zużycia tylko dla testu P2 (data.sql zostaje bez zmian).
-- Drugie zużycie szamponu w tym samym okresie: szampon ma się mimo to pojawić w wyniku tylko raz.
-- Zużycie płynu do szyb dzień później: poza badanym okresem.
INSERT INTO usage (product_id, product_name, quantity_used, unit, used_at)
VALUES
    (1, 'Szampon samochodowy', 2.00, 'litr', '2026-10-24 09:00:00'),
    (3, 'Płyn do szyb', 0.40, 'litr', '2026-10-25 08:00:00');
