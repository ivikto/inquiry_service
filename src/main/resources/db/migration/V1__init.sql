CREATE TABLE Inquiry
(
    GUID          UUID PRIMARY KEY                     DEFAULT gen_random_uuid(),
    productRefId  UUID                        NOT NULL,
    customerRefId UUID                        NOT NULL,
    managerRefId  UUID                        NOT NULL,
    source        VARCHAR(100)                NOT NULL,
    comment       TEXT,
    status        VARCHAR(100)                NOT NULL,
    note          TEXT,
    created_at    TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT now(),
    updated_at    TIMESTAMP WITHOUT TIME ZONE NOT NULL DEFAULT now(),
    customer      VARCHAR(50)                 NOT NULL,
    email         VARCHAR(50)                 NOT NULL
);

INSERT INTO Inquiry (GUID, productRefId, customerRefId, managerRefId, source, comment, status, note, created_at,
                     updated_at, customer, email)
VALUES (gen_random_uuid(), '12345678-1234-1234-1234-123456789012',
        '12345678-1234-1234-1234-123456789022',
        '12345678-1234-1234-1234-123456789032',
        'Site',
        'Test comment',
        'NEW',
        'Test manager note',
        now(),
        now(),
        'Ivikto',
        'ivikto@mail.ru');

INSERT INTO Inquiry (GUID, productRefId, customerRefId, managerRefId, source, comment, status, note, created_at,
                     updated_at, customer, email)
VALUES (gen_random_uuid(), '12345678-1234-1234-1234-123456789013',
        '12345678-1234-1234-1234-123456789023',
        '12345678-1234-1234-1234-123456789033',
        'Telegram',
        'Test comment two',
        'NEW',
        'Test manager note two',
        now(),
        now(),
        'Max',
        'max@mail.ru');

INSERT INTO Inquiry (GUID, productRefId, customerRefId, managerRefId, source, comment, status, note, created_at,
                     updated_at, customer, email)
VALUES (gen_random_uuid(), '12345678-1234-1234-1234-123456789014',
        '12345678-1234-1234-1234-123456789024',
        '12345678-1234-1234-1234-123456789034',
        'Avito',
        'Test comment three',
        'NEW',
        'Test manager note three',
        now(),
        now(),
        'Serg',
        'Serg@mail.ru');

INSERT INTO Inquiry (GUID, productRefId, customerRefId, managerRefId, source, comment, status, note, created_at,
                     updated_at, customer, email)
VALUES (gen_random_uuid(), '12345678-1234-1234-1234-123456789015',
        '12345678-1234-1234-1234-123456789025',
        '12345678-1234-1234-1234-123456789035',
        'Site',
        'Test comment four',
        'IN_PROGRESS',
        'Test manager note four',
        now(),
        now(),
        'X-man',
        'x-man@mail.ru');

INSERT INTO Inquiry (GUID, productRefId, customerRefId, managerRefId, source, comment, status, note, created_at,
                     updated_at, customer, email)
VALUES (gen_random_uuid(), '12345678-1234-1234-1234-123456789016',
        '12345678-1234-1234-1234-123456789026',
        '12345678-1234-1234-1234-123456789036',
        'Site',
        'Test comment five',
        'PAID',
        'Test manager note five',
        now(),
        now(),
        'Casper',
        'casper@mail.ru');

INSERT INTO Inquiry (GUID, productRefId, customerRefId, managerRefId, source, comment, status, note, created_at,
                     updated_at, customer, email)
VALUES (gen_random_uuid(), '12345678-1234-1234-1234-123456789017',
        '12345678-1234-1234-1234-123456789027',
        '12345678-1234-1234-1234-123456789037',
        'Site',
        'Test comment six',
        'REJECTED',
        'Test manager note six',
        now(),
        now(),
        'Terminator',
        'terminator@mail.ru');