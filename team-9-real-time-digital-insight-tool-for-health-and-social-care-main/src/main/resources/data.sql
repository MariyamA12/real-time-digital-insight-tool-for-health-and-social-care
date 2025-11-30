-- Intentionally clear the 'placement' table (use cautiously)
DELETE FROM placement;

-- Temporarily disable foreign key checks for bulk insert operations
SET FOREIGN_KEY_CHECKS = 0;

-- Insert placement records
INSERT INTO placement (PlacementID, PlacementName, PlacementLocation, PlacementCapacity, PlacementType, PlacementPhone, PlacementEmail, PlacementAddress, PlacementPostcode)
VALUES
    (1, "Ty Hafan Care", "St Asaph", 60, "Specialized Care", "+44 7890123412", "tyhafan.stasaph@example.com", "10 Bridge Street", "LL17 0RD"),
    (2, "Welsh Emergency Support", "Swansea", 12, "Emergency Care", "+44 7987234567", "emergency.swansea@example.com", "25 Park Lane", "SA1 3DJ"),
    (3, "Dewi Health Services", "St Davids", 45, "Mental Health", "+44 9876543210", "dewisant.stdavids@example.com", "7 High Street", "SA62 6SL"),
    (4, "Meadow View Home", "Cardiff", 130, "Long-term", "+44 7654312345", "meadowview.cardiff@example.com", "30 Cowbridge Road East", "CF11 9DU"),
    (5, "Newport Health Center", "Newport", 120, "Mental Health", "+44 7898765432", "mentalhealth.newport@example.com", "15 Queens Road", "NP19 9CY"),
    (6, "Pen-y-Bryn Home", "Wrexham", 0, "Long-term", "+44 7654991234", "penybryn.wrexham@example.com", "5 Rhosddu Road", "LL11 2LP"),
    (7, "Swansea Support Care", "Swansea", 180, "Long-term, Emergency Care, Specialized Care", "+44 7890123456", "multi.swansea@example.com", "32 Oystermouth Road", "SA1 3RD");

-- Insert facility records
INSERT INTO facility (placementID, facilityName)
VALUES
    (1, "24/7 Help care"), (1, "Private room"), (1, "Wheelchair accessibility"),
    (2, "24/7 Help care"),
    (3, "WI-FI"), (3, "Wheelchair accessibility"),
    (4, "WI-FI"), (4, "24/7 Help care"),
    (5, "24/7 Help care"),
    (6, "Wheelchair accessibility"), (6, "WI-FI"), (6, "24/7 Help care"),
    (7, "Wheelchair accessibility"), (7, "WI-FI"), (7, "24/7 Help care");

-- Insert role data (avoid duplication)
INSERT IGNORE INTO roles (RoleID, Name) VALUES
    (1, 'NHS Worker'),
    (2, 'Care Provider'),
    (3, 'Social Services');

-- Insert sample user approvals
INSERT IGNORE INTO user_approvals (username, password, status, roleID)
VALUES
    ('Username672', 'password123', 'Pending', 1),
    ('zara.thompson', 'password', 'Pending', 1),
    ('leo.carter', 'password', 'Pending', 2),
    ('maya.evans', 'password', 'Pending', 1),
    ('larry.smith', 'password', 'Pending', 1);

-- Remove duplicate usernames in 'user_approvals'
DELETE FROM user_approvals
WHERE id NOT IN (
    SELECT MIN(id)
    FROM user_approvals
    GROUP BY username
);

-- Clean up 'users' table to match only approved users
DELETE FROM users
WHERE Username NOT IN (
    SELECT username FROM user_approvals WHERE status = 'Approved'
);

-- Re-enable foreign key checks
SET FOREIGN_KEY_CHECKS = 1;
